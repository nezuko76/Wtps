package com.thucphamsach.backend_ecommerce.service;

import com.thucphamsach.backend_ecommerce.dto.response.DashboardResponse;
import com.thucphamsach.backend_ecommerce.dto.response.ProductResponse;
import com.thucphamsach.backend_ecommerce.enity.Enums.OrderStatus;
import com.thucphamsach.backend_ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;

    public DashboardResponse getDashboard() {
        long totalOrders = orderRepository.count();
        long pendingOrders = orderRepository.countByStatus(OrderStatus.PENDING);
        long totalUsers = userRepository.count();
        long totalProducts = productRepository.count();

        List<ProductResponse> topProducts = productRepository
                .findAll(PageRequest.of(0, 5, org.springframework.data.domain.Sort.by("soldCount").descending()))
                .getContent().stream().map(productService::toResponse).toList();

        return DashboardResponse.builder()
                .totalRevenue(BigDecimal.ZERO)
                .revenueThisMonth(BigDecimal.ZERO)
                .totalOrders(totalOrders)
                .pendingOrders(pendingOrders)
                .totalUsers(totalUsers)
                .totalProducts(totalProducts)
                .lowStockProducts(0L)
                .revenueChart(new java.util.ArrayList<>())
                .topProducts(topProducts)
                .build();
    }
}
