package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
@Entity @Table(name = "buyers")
public class Buyer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.EAGER) @JoinColumn(name = "user_id", nullable = false, unique = true) private User user;
    @Column(name = "company_name", nullable = false) private String companyName;
    @Column(nullable = false) private String city;
    @Column(name = "delivery_address", nullable = false) private String deliveryAddress;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; } public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}
