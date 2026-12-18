package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name = "warehouses")
public class Warehouse {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "supplier_id", nullable = false) private Supplier supplier;
    @Column(nullable = false) private String name;
    @Column(nullable = false) private String city;
    @Column(nullable = false) private String address;
    @Column(name = "capacity_kg", nullable = false) private BigDecimal capacityKg = BigDecimal.ZERO;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Supplier getSupplier() { return supplier; } public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; } public void setAddress(String address) { this.address = address; }
    public BigDecimal getCapacityKg() { return capacityKg; } public void setCapacityKg(BigDecimal capacityKg) { this.capacityKg = capacityKg; }
}
