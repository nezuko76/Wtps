package com.thucphamsach.backend_ecommerce.enity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "products")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Product {

    @Id
    private String id;

    // Lưu trực tiếp thông tin category thay vì FK
    private String categoryId;
    private String categoryName;

    private String name;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer stockQuantity;
    private String description;
    private String certifications;
    private String origin;
    private String unit;

    @JsonProperty("isFeatured")
    @Builder.Default
    private boolean isFeatured = false;

    @JsonProperty("isActive")
    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private int soldCount = 0;

    // Embed ảnh trực tiếp vào document (không cần collection riêng)
    @Builder.Default
    private List<ProductImage> images = new ArrayList<>();

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    // Inner class — embed trong Product document
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class ProductImage {
        private String imageUrl;
        private boolean isPrimary;
        private int sortOrder;
    }
}
