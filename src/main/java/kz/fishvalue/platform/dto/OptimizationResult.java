package kz.fishvalue.platform.dto;
import java.math.BigDecimal;
public record OptimizationResult(
    Long productId,
    String productName,
    String supplierName,
    String city,
    BigDecimal pricePerKg,
    BigDecimal availableKg,
    BigDecimal deliveryCostKzt,
    int estimatedHours,
    double rating,
    double score
) {}
