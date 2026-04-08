package com.thucphamsach.backend_ecommerce.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongoAuditing
public class MongoConfig {

    // Auditing tự động set createdAt, updatedAt
    // khi dùng @CreatedDate, @LastModifiedDate trong entity
}
