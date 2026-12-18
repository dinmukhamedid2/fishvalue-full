package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name = "suppliers")
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.EAGER) @JoinColumn(name = "user_id", nullable = false, unique = true) private User user;
    @Column(name = "company_name", nullable = false) private String companyName;
    @Column(nullable = false) private String city;
    private String address;
    @Column(nullable = false, precision = 3, scale = 2) private BigDecimal rating = new BigDecimal("4.50");
    @Column(name = "is_verified", nullable = false) private Boolean verified = true;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; } public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; } public void setAddress(String address) { this.address = address; }
    public BigDecimal getRating() { return rating; } public void setRating(BigDecimal rating) { this.rating = rating; }
    public Boolean getVerified() { return verified; } public void setVerified(Boolean verified) { this.verified = verified; }
}
