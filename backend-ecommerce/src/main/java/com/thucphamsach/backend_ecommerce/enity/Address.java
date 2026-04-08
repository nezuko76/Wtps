package com.thucphamsach.backend_ecommerce.enity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "addresses")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Address {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String recipientName;

    private String phone;

    private String detail;
    private String fullAddress;
    private String province;
    private String district;
    private String ward;

    @Builder.Default
    private boolean isDefault = false;
}
