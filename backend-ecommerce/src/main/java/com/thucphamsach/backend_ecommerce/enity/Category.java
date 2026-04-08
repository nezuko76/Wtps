package com.thucphamsach.backend_ecommerce.enity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "categories")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Category {

    @Id
    private String id;

    private String name;
    private String slug;
    private String description;
    private String imageUrl;

    @Builder.Default
    private int sortOrder = 0;

    @JsonProperty("isActive")
    @Builder.Default
    private boolean isActive = true;

    @CreatedDate
    private LocalDateTime createdAt;
}
