package com.thucphamsach.backend_ecommerce.enity;

import com.thucphamsach.backend_ecommerce.enity.Enums.OrderStatus;
import com.thucphamsach.backend_ecommerce.enity.Enums.PaymentMethod;
import com.thucphamsach.backend_ecommerce.enity.Enums.PaymentStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "orders")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Order {

    @Id
    private String id;

    @Indexed
    private String userId;
    private String userEmail;

    // Embed items — không cần collection riêng
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    // Embed địa chỉ tại thời điểm đặt hàng (snapshot)
    private ShippingAddress shippingAddress;

    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;

    private PaymentMethod paymentMethod;

    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.UNPAID;

    private BigDecimal subtotal;
    private BigDecimal shippingFee;
    private BigDecimal discountAmount;
    private BigDecimal totalAmount;

    private String couponCode;
    private String notes;

    @CreatedDate
    private LocalDateTime createdAt;

    // Inner classes
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class OrderItem {
        private String productId;
        private String productNameSnapshot;
        private String productImageSnapshot;
        private int quantity;
        private BigDecimal priceAtPurchase;
        private BigDecimal subtotal;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class ShippingAddress {
        private String recipientName;
        private String phone;
        private String detail;
        private String fullAddress;
        private String province;
        private String district;
        private String ward;
    }
}
