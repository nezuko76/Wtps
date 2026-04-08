package com.thucphamsach.backend_ecommerce.enity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "cart_items")
@CompoundIndex(def = "{'userId': 1, 'productId': 1}", unique = true)
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CartItem {

    @Id
    private String id;

    private String userId;
    private String productId;
    private String productName;
    private String productImage;
    private java.math.BigDecimal price;
    private int quantity;
}
