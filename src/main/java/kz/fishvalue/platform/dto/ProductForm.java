package kz.fishvalue.platform.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public class ProductForm {
    private Long id;
    @NotBlank private String name;
    @NotBlank private String fishSpecies;
    @NotNull private Integer categoryId;
    @NotNull @DecimalMin("0.01") private BigDecimal pricePerKg;
    @NotBlank private String storageCondition;
    private String description;
    private String imageUrl;
    private Long warehouseId;
    @DecimalMin("0.00") private BigDecimal initialQuantityKg = BigDecimal.ZERO;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getFishSpecies() { return fishSpecies; } public void setFishSpecies(String fishSpecies) { this.fishSpecies = fishSpecies; }
    public Integer getCategoryId() { return categoryId; } public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public BigDecimal getPricePerKg() { return pricePerKg; } public void setPricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; }
    public String getStorageCondition() { return storageCondition; } public void setStorageCondition(String storageCondition) { this.storageCondition = storageCondition; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Long getWarehouseId() { return warehouseId; } public void setWarehouseId(Long warehouseId) { this.warehouseId = warehouseId; }
    public BigDecimal getInitialQuantityKg() { return initialQuantityKg; } public void setInitialQuantityKg(BigDecimal initialQuantityKg) { this.initialQuantityKg = initialQuantityKg; }
}
