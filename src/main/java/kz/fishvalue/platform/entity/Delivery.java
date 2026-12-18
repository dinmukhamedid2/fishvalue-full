package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name = "deliveries")
public class Delivery {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.EAGER) @JoinColumn(name = "order_id", nullable = false, unique = true) private Order order;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "assigned_manager_id") private User assignedManager;
    @Column(name = "delivery_address", nullable = false) private String deliveryAddress;
    @Column(name = "delivery_cost_kzt", nullable = false) private BigDecimal deliveryCostKzt = BigDecimal.ZERO;
    @Column(name = "estimated_hours", nullable = false) private Integer estimatedHours = 24;
    @Column(nullable = false) private String status = "NEW";
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt = LocalDateTime.now();
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; } public void setOrder(Order order) { this.order = order; }
    public User getAssignedManager() { return assignedManager; } public void setAssignedManager(User assignedManager) { this.assignedManager = assignedManager; }
    public String getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public BigDecimal getDeliveryCostKzt() { return deliveryCostKzt; } public void setDeliveryCostKzt(BigDecimal deliveryCostKzt) { this.deliveryCostKzt = deliveryCostKzt; }
    public Integer getEstimatedHours() { return estimatedHours; } public void setEstimatedHours(Integer estimatedHours) { this.estimatedHours = estimatedHours; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
