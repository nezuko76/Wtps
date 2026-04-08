package com.thucphamsach.backend_ecommerce.enity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "reviews")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Review {

    @Id
    private String id;

    @Indexed
    private String productId;
    private String userId;
    private String userName;
    private String userAvatar;

    private int rating;
    private String comment;

    @Builder.Default
    private boolean visible = true;

    @CreatedDate
    private LocalDateTime createdAt;
}
