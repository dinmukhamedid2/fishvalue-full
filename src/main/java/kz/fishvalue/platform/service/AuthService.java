package kz.fishvalue.platform.service;
import kz.fishvalue.platform.dto.RegisterRequest;
import kz.fishvalue.platform.entity.*;
import kz.fishvalue.platform.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final SupplierRepository supplierRepository;
    private final BuyerRepository buyerRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthService(UserRepository u, RoleRepository r, SupplierRepository s, BuyerRepository b, PasswordEncoder p) {
        this.userRepository = u; this.roleRepository = r; this.supplierRepository = s; this.buyerRepository = b; this.passwordEncoder = p;
    }
    @Transactional
    public void register(RegisterRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email уже зарегистрирован");
        }
        String roleName = ("SUPPLIER".equals(req.getRoleName())) ? "SUPPLIER" : "BUYER";
        Role role = roleRepository.findByName(roleName).orElseThrow();
        User u = new User();
        u.setEmail(req.getEmail());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setFullName(req.getFullName());
        u.setPhone(req.getPhone());
        u.setRole(role);
        userRepository.save(u);
        if ("SUPPLIER".equals(roleName)) {
            Supplier s = new Supplier();
            s.setUser(u);
            s.setCompanyName(req.getCompanyName() != null && !req.getCompanyName().isBlank() ? req.getCompanyName() : req.getFullName());
            s.setCity(req.getCity() != null && !req.getCity().isBlank() ? req.getCity() : "Уральск");
            s.setAddress(req.getAddress());
            supplierRepository.save(s);
        } else {
            Buyer b = new Buyer();
            b.setUser(u);
            b.setCompanyName(req.getCompanyName() != null && !req.getCompanyName().isBlank() ? req.getCompanyName() : req.getFullName());
            b.setCity(req.getCity() != null && !req.getCity().isBlank() ? req.getCity() : "Атырау");
            b.setDeliveryAddress(req.getAddress() != null && !req.getAddress().isBlank() ? req.getAddress() : "Центральный склад");
            buyerRepository.save(b);
        }
    }
}
