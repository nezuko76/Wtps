package com.thucphamsach.backend_ecommerce.enity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.thucphamsach.backend_ecommerce.enity.Enums.DiscountType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "coupons")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Coupon {

    @Id
    private String id;

    @Indexed(unique = true)
    private String code;

    private DiscountType discountType;
    private BigDecimal discountValue;
    private BigDecimal minOrderAmount;
    private BigDecimal maxDiscountAmount;

    private Integer usageLimit;
    @Builder.Default
    private int usedCount = 0;

    private LocalDateTime expiresAt;
    private String description;

    @JsonProperty("isActive")
    @Builder.Default
    private boolean isActive = true;

    private LocalDateTime createdAt;
}
