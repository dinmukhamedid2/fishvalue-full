package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name = "order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "order_id", nullable = false) private Order order;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "product_id", nullable = false) private Product product;
    @Column(name = "quantity_kg", nullable = false) private BigDecimal quantityKg;
    @Column(name = "unit_price_kzt", nullable = false) private BigDecimal unitPriceKzt;
    @Column(name = "line_total_kzt", nullable = false) private BigDecimal lineTotalKzt;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; } public void setOrder(Order order) { this.order = order; }
    public Product getProduct() { return product; } public void setProduct(Product product) { this.product = product; }
    public BigDecimal getQuantityKg() { return quantityKg; } public void setQuantityKg(BigDecimal quantityKg) { this.quantityKg = quantityKg; }
    public BigDecimal getUnitPriceKzt() { return unitPriceKzt; } public void setUnitPriceKzt(BigDecimal unitPriceKzt) { this.unitPriceKzt = unitPriceKzt; }
    public BigDecimal getLineTotalKzt() { return lineTotalKzt; } public void setLineTotalKzt(BigDecimal lineTotalKzt) { this.lineTotalKzt = lineTotalKzt; }
}
