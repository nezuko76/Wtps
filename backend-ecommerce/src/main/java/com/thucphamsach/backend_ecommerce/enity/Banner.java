package com.thucphamsach.backend_ecommerce.enity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "banners")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Banner {

    @Id
    private String id;

    private String title;
    private String imageUrl;
    private String linkUrl;
    private int sortOrder;

    @JsonProperty("isActive")
    @Builder.Default
    private boolean isActive = true;
}
