package kz.fishvalue.platform.service;
import kz.fishvalue.platform.dto.ProductForm;
import kz.fishvalue.platform.entity.*;
import kz.fishvalue.platform.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@Service
public class PlatformService {
    private final UserRepository userRepository;
    private final SupplierRepository supplierRepository;
    private final BuyerRepository buyerRepository;
    private final CategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final PriceHistoryRepository priceHistoryRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final DeliveryRepository deliveryRepository;

    public PlatformService(UserRepository u, SupplierRepository s, BuyerRepository b, CategoryRepository c,
                           WarehouseRepository w, ProductRepository p, InventoryRepository i, PriceHistoryRepository ph,
                           OrderRepository o, OrderItemRepository oi, DeliveryRepository d) {
        this.userRepository = u; this.supplierRepository = s; this.buyerRepository = b; this.categoryRepository = c;
        this.warehouseRepository = w; this.productRepository = p; this.inventoryRepository = i;
        this.priceHistoryRepository = ph; this.orderRepository = o; this.orderItemRepository = oi; this.deliveryRepository = d;
    }

    public Map<String, Object> dashboardStats() {
        List<Order> orders = orderRepository.findAll();
        BigDecimal revenue = orders.stream()
            .filter(o -> !"CANCELLED".equals(o.getStatus()))
            .map(Order::getTotalAmountKzt).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalStock = inventoryRepository.findAll().stream()
            .map(Inventory::getQuantityKg).reduce(BigDecimal.ZERO, BigDecimal::add);
        long activeSuppliers = supplierRepository.findAll().stream().filter(s -> Boolean.TRUE.equals(s.getVerified())).count();
        long lowStockCount = inventoryRepository.findAll().stream()
            .filter(i -> i.getQuantityKg().compareTo(i.getMinThresholdKg()) < 0).count();
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("revenueKzt", revenue);
        stats.put("ordersCount", orders.size());
        stats.put("activeSuppliers", activeSuppliers);
        stats.put("stockKg", totalStock);
        stats.put("lowStockCount", lowStockCount);
        return stats;
    }

    public List<Product> searchProducts(String q, Integer categoryId, String sort) {
        List<Product> items = productRepository.findAll().stream().filter(p -> Boolean.TRUE.equals(p.getActive())).toList();
        return items.stream()
            .filter(p -> q == null || q.isBlank() || p.getName().toLowerCase().contains(q.toLowerCase()) || p.getFishSpecies().toLowerCase().contains(q.toLowerCase()))
            .filter(p -> categoryId == null || p.getCategory().getId().equals(categoryId))
            .sorted("price_desc".equals(sort) ? Comparator.comparing(Product::getPricePerKg).reversed() : Comparator.comparing(Product::getPricePerKg))
            .toList();
    }

    @Transactional
    public void saveProduct(ProductForm form, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Supplier supplier = supplierRepository.findByUserId(user.getId()).orElseThrow(() -> new IllegalArgumentException("Профиль поставщика не найден"));
        Category cat = categoryRepository.findById(form.getCategoryId()).orElseThrow();
        Product p;
        if (form.getId() != null) {
            p = productRepository.findById(form.getId()).orElseThrow();
            if (!p.getSupplier().getId().equals(supplier.getId()) && !"ADMIN".equals(user.getRole().getName())) {
                throw new IllegalArgumentException("Нет прав на редактирование чужого товара");
            }
            if (p.getPricePerKg().compareTo(form.getPricePerKg()) != 0) {
                PriceHistory ph = new PriceHistory();
                ph.setProduct(p);
                ph.setOldPricePerKg(p.getPricePerKg());
                ph.setNewPricePerKg(form.getPricePerKg());
                priceHistoryRepository.save(ph);
            }
        } else {
            p = new Product();
            p.setSupplier(supplier);
        }
        p.setCategory(cat);
        p.setName(form.getName());
        p.setFishSpecies(form.getFishSpecies());
        p.setPricePerKg(form.getPricePerKg());
        p.setStorageCondition(form.getStorageCondition());
        p.setDescription(form.getDescription());
        p.setImageUrl(form.getImageUrl());
        productRepository.save(p);

        if (form.getWarehouseId() != null) {
            Warehouse w = warehouseRepository.findById(form.getWarehouseId()).orElseThrow();
            Inventory inv = inventoryRepository.findByProductId(p.getId()).orElseGet(() -> {
                Inventory ni = new Inventory();
                ni.setProduct(p); ni.setWarehouse(w);
                return ni;
            });
            inv.setQuantityKg(form.getInitialQuantityKg() != null ? form.getInitialQuantityKg() : BigDecimal.ZERO);
            inv.setUpdatedAt(LocalDateTime.now());
            inventoryRepository.save(inv);
        }
    }

    @Transactional
    public void createOrder(Long productId, BigDecimal qtyKg, String address, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Buyer buyer = buyerRepository.findByUserId(user.getId()).orElseThrow(() -> new IllegalArgumentException("Профиль покупателя не найден"));
        Product p = productRepository.findById(productId).orElseThrow();
        Inventory inv = inventoryRepository.findByProductId(p.getId()).orElseThrow(() -> new IllegalArgumentException("Нет остатков на складе"));
        if (inv.getQuantityKg().compareTo(qtyKg) < 0) {
            throw new IllegalArgumentException("Недостаточно товара на складе");
        }
        inv.setQuantityKg(inv.getQuantityKg().subtract(qtyKg));
        inv.setUpdatedAt(LocalDateTime.now());
        inventoryRepository.save(inv);

        BigDecimal total = p.getPricePerKg().multiply(qtyKg);
        Order o = new Order();
        o.setOrderNumber("FV-" + System.currentTimeMillis());
        o.setBuyer(buyer);
        o.setSupplier(p.getSupplier());
        o.setStatus("NEW");
        o.setTotalAmountKzt(total);
        orderRepository.save(o);

        OrderItem oi = new OrderItem();
        oi.setOrder(o); oi.setProduct(p); oi.setQuantityKg(qtyKg); oi.setUnitPriceKzt(p.getPricePerKg()); oi.setLineTotalKzt(total);
        orderItemRepository.save(oi);

        Delivery d = new Delivery();
        d.setOrder(o);
        d.setDeliveryAddress(address != null && !address.isBlank() ? address : buyer.getDeliveryAddress());
        d.setDeliveryCostKzt(new BigDecimal("25000"));
        d.setEstimatedHours(18);
        d.setStatus("NEW");
        deliveryRepository.save(d);
    }

    @Transactional
    public void updateOrderStatus(Long orderId, String status) {
        Order o = orderRepository.findById(orderId).orElseThrow();
        o.setStatus(status);
        orderRepository.save(o);
    }

    @Transactional
    public void updateInventory(Long inventoryId, BigDecimal newQty) {
        Inventory inv = inventoryRepository.findById(inventoryId).orElseThrow();
        inv.setQuantityKg(newQty);
        inv.setUpdatedAt(LocalDateTime.now());
        inventoryRepository.save(inv);
    }

    @Transactional
    public void updateDelivery(Long deliveryId, String status, String managerEmail) {
        Delivery d = deliveryRepository.findById(deliveryId).orElseThrow();
        d.setStatus(status);
        d.setUpdatedAt(LocalDateTime.now());
        if (managerEmail != null) {
            userRepository.findByEmail(managerEmail).ifPresent(d::setAssignedManager);
        }
        deliveryRepository.save(d);
    }

    public List<Category> categories() { return categoryRepository.findAll(); }
    public List<Supplier> suppliers() { return supplierRepository.findAll(); }
    public List<Inventory> inventories() { return inventoryRepository.findAll(); }
    public List<Warehouse> warehouses() { return warehouseRepository.findAll(); }
    public List<Order> orders() { return orderRepository.findAll(); }
    public List<Delivery> deliveries() { return deliveryRepository.findAll(); }
    public List<User> users() { return userRepository.findAll(); }
    public List<PriceHistory> priceHistory() { return priceHistoryRepository.findAll(); }
}
