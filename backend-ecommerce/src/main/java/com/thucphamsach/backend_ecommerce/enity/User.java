package com.thucphamsach.backend_ecommerce.enity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.thucphamsach.backend_ecommerce.enity.Enums.Role;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDateTime;

@Document(collection = "users")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String email;

    @Field("password")
    private String passwordHash;

    private String fullName;

    @Field("phone_number")
    private String phone;

    @Builder.Default
    private Role role = Role.CUSTOMER;

    @JsonProperty("isActive")
    @Builder.Default
    private boolean isActive = true;

    @Field("email_verified")
    @Builder.Default
    private boolean emailVerified = false;

    private String emailVerificationToken;
    private String googleId;
    private String avatarUrl;

    private String passwordResetOtp;
    private LocalDateTime otpExpiresAt;
    private LocalDateTime lastLogin;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
