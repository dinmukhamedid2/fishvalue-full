package kz.fishvalue.platform.service;
import kz.fishvalue.platform.dto.OptimizationResult;
import kz.fishvalue.platform.entity.*;
import kz.fishvalue.platform.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
@Service
public class OptimizationService {
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    public OptimizationService(ProductRepository p, InventoryRepository i) {
        this.productRepository = p; this.inventoryRepository = i;
    }
    public List<OptimizationResult> rankOffers(String targetCity, BigDecimal requiredKg) {
        List<OptimizationResult> list = new ArrayList<>();
        for (Product p : productRepository.findAll()) {
            if (!Boolean.TRUE.equals(p.getActive())) continue;
            BigDecimal qty = inventoryRepository.findByProductId(p.getId()).map(Inventory::getQuantityKg).orElse(BigDecimal.ZERO);
            if (qty.compareTo(requiredKg) < 0) continue;
            boolean sameCity = p.getSupplier().getCity().equalsIgnoreCase(targetCity);
            int hours = sameCity ? 6 : 24;
            BigDecimal deliveryCost = sameCity ? new BigDecimal("12000") : new BigDecimal("32000");
            double rating = p.getSupplier().getRating().doubleValue();
            double priceScore = 100000.0 / Math.max(p.getPricePerKg().doubleValue(), 1.0);
            double deliveryScore = 100000.0 / Math.max(deliveryCost.doubleValue(), 1.0);
            double score = priceScore * 0.45 + deliveryScore * 0.25 + (rating * 20.0) * 0.20 + (48.0 / hours) * 0.10;
            list.add(new OptimizationResult(
                p.getId(), p.getName(), p.getSupplier().getCompanyName(), p.getSupplier().getCity(),
                p.getPricePerKg(), qty, deliveryCost, hours, rating, Math.round(score * 100.0) / 100.0
            ));
        }
        list.sort(Comparator.comparingDouble(OptimizationResult::score).reversed());
        return list;
    }
}
