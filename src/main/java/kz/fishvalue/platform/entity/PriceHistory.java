package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name = "price_history")
public class PriceHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "product_id", nullable = false) private Product product;
    @Column(name = "old_price_per_kg", nullable = false) private BigDecimal oldPricePerKg;
    @Column(name = "new_price_per_kg", nullable = false) private BigDecimal newPricePerKg;
    @Column(name = "changed_at", nullable = false) private LocalDateTime changedAt = LocalDateTime.now();
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Product getProduct() { return product; } public void setProduct(Product product) { this.product = product; }
    public BigDecimal getOldPricePerKg() { return oldPricePerKg; } public void setOldPricePerKg(BigDecimal oldPricePerKg) { this.oldPricePerKg = oldPricePerKg; }
    public BigDecimal getNewPricePerKg() { return newPricePerKg; } public void setNewPricePerKg(BigDecimal newPricePerKg) { this.newPricePerKg = newPricePerKg; }
    public LocalDateTime getChangedAt() { return changedAt; } public void setChangedAt(LocalDateTime changedAt) { this.changedAt = changedAt; }
}
