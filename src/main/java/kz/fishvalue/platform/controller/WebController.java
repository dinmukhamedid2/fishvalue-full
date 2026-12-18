package kz.fishvalue.platform.controller;
import jakarta.validation.Valid;
import kz.fishvalue.platform.dto.*;
import kz.fishvalue.platform.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;
@Controller
public class WebController {
    private final PlatformService platformService;
    private final AuthService authService;
    private final OptimizationService optimizationService;
    public WebController(PlatformService p, AuthService a, OptimizationService o) {
        this.platformService = p; this.authService = a; this.optimizationService = o;
    }

    @GetMapping("/") public String home(Model m) { m.addAttribute("stats", platformService.dashboardStats()); return "index"; }
    @GetMapping("/login") public String login() { return "auth/login"; }
    @GetMapping("/register") public String registerForm(Model m) { m.addAttribute("req", new RegisterRequest()); return "auth/register"; }
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("req") RegisterRequest req, BindingResult br, Model m) {
        if (br.hasErrors()) return "auth/register";
        authService.register(req);
        return "redirect:/login?registered";
    }

    @GetMapping("/catalog")
    public String catalog(@RequestParam(required = false) String q,
                          @RequestParam(required = false) Integer categoryId,
                          @RequestParam(required = false) String sort, Model m) {
        m.addAttribute("products", platformService.searchProducts(q, categoryId, sort));
        m.addAttribute("categories", platformService.categories());
        return "catalog/list";
    }

    @GetMapping("/suppliers")
    public String suppliers(Model m) { m.addAttribute("suppliers", platformService.suppliers()); return "suppliers/list"; }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(defaultValue = "Атырау") String city,
                            @RequestParam(defaultValue = "100") BigDecimal qtyKg, Model m) {
        m.addAttribute("stats", platformService.dashboardStats());
        m.addAttribute("offers", optimizationService.rankOffers(city, qtyKg));
        m.addAttribute("city", city);
        m.addAttribute("qtyKg", qtyKg);
        m.addAttribute("priceHistory", platformService.priceHistory());
        return "dashboard/index";
    }

    @GetMapping("/products/new")
    public String newProduct(Model m) {
        m.addAttribute("form", new ProductForm());
        m.addAttribute("categories", platformService.categories());
        m.addAttribute("warehouses", platformService.warehouses());
        return "catalog/form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@Valid @ModelAttribute("form") ProductForm form, BindingResult br, Authentication auth, Model m) {
        if (br.hasErrors()) {
            m.addAttribute("categories", platformService.categories());
            m.addAttribute("warehouses", platformService.warehouses());
            return "catalog/form";
        }
        platformService.saveProduct(form, auth.getName());
        return "redirect:/catalog";
    }

    @GetMapping("/orders")
    public String orders(Model m) {
        m.addAttribute("orders", platformService.orders());
        m.addAttribute("products", platformService.searchProducts(null, null, null));
        return "orders/list";
    }

    @PostMapping("/orders/create")
    public String createOrder(@RequestParam Long productId, @RequestParam BigDecimal qtyKg,
                              @RequestParam(required = false) String address, Authentication auth) {
        platformService.createOrder(productId, qtyKg, address, auth.getName());
        return "redirect:/orders";
    }

    @PostMapping("/orders/{id}/status")
    public String orderStatus(@PathVariable Long id, @RequestParam String status) {
        platformService.updateOrderStatus(id, status);
        return "redirect:/orders";
    }

    @GetMapping("/warehouse")
    public String warehouse(Model m) {
        m.addAttribute("inventories", platformService.inventories());
        m.addAttribute("warehouses", platformService.warehouses());
        return "warehouse/list";
    }

    @PostMapping("/warehouse/{id}/qty")
    public String updateQty(@PathVariable Long id, @RequestParam BigDecimal quantityKg) {
        platformService.updateInventory(id, quantityKg);
        return "redirect:/warehouse";
    }

    @GetMapping("/deliveries")
    public String deliveries(Model m) { m.addAttribute("deliveries", platformService.deliveries()); return "deliveries/list"; }

    @PostMapping("/deliveries/{id}/status")
    public String deliveryStatus(@PathVariable Long id, @RequestParam String status, Authentication auth) {
        platformService.updateDelivery(id, status, auth.getName());
        return "redirect:/deliveries";
    }

    @GetMapping("/admin/users")
    public String users(Model m) { m.addAttribute("users", platformService.users()); return "dashboard/users"; }

    @GetMapping("/api/health")
    @ResponseBody
    public Map<String, Object> health() { return Map.of("status", "OK", "service", "FishValue", "currency", "₸"); }
}
