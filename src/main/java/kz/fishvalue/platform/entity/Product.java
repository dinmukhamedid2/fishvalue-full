package kz.fishvalue.platform.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "supplier_id", nullable = false) private Supplier supplier;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "category_id", nullable = false) private Category category;
    @Column(nullable = false) private String name;
    @Column(name = "fish_species", nullable = false) private String fishSpecies;
    @Column(name = "price_per_kg", nullable = false) private BigDecimal pricePerKg;
    @Column(name = "storage_condition", nullable = false) private String storageCondition;
    private String description;
    @Column(name = "image_url") private String imageUrl;
    @Column(name = "is_active", nullable = false) private Boolean active = true;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt = LocalDateTime.now();
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Supplier getSupplier() { return supplier; } public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public Category getCategory() { return category; } public void setCategory(Category category) { this.category = category; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getFishSpecies() { return fishSpecies; } public void setFishSpecies(String fishSpecies) { this.fishSpecies = fishSpecies; }
    public BigDecimal getPricePerKg() { return pricePerKg; } public void setPricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; }
    public String getStorageCondition() { return storageCondition; } public void setStorageCondition(String storageCondition) { this.storageCondition = storageCondition; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Boolean getActive() { return active; } public void setActive(Boolean active) { this.active = active; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
