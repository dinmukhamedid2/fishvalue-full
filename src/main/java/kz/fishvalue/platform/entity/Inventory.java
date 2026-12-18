package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name = "inventory")
public class Inventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "warehouse_id", nullable = false) private Warehouse warehouse;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "product_id", nullable = false) private Product product;
    @Column(name = "quantity_kg", nullable = false) private BigDecimal quantityKg = BigDecimal.ZERO;
    @Column(name = "min_threshold_kg", nullable = false) private BigDecimal minThresholdKg = new BigDecimal("50.00");
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt = LocalDateTime.now();
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Warehouse getWarehouse() { return warehouse; } public void setWarehouse(Warehouse warehouse) { this.warehouse = warehouse; }
    public Product getProduct() { return product; } public void setProduct(Product product) { this.product = product; }
    public BigDecimal getQuantityKg() { return quantityKg; } public void setQuantityKg(BigDecimal quantityKg) { this.quantityKg = quantityKg; }
    public BigDecimal getMinThresholdKg() { return minThresholdKg; } public void setMinThresholdKg(BigDecimal minThresholdKg) { this.minThresholdKg = minThresholdKg; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
