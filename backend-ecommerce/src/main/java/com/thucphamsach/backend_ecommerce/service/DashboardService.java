package com.thucphamsach.backend_ecommerce.service;

import com.thucphamsach.backend_ecommerce.dto.response.DashboardResponse;
import com.thucphamsach.backend_ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;

    public DashboardResponse getDashboard() {
        List<Map<String, Object>> chart = Collections.emptyList();

        return DashboardResponse.builder()
                .totalRevenue(java.math.BigDecimal.ZERO)
                .revenueThisMonth(java.math.BigDecimal.ZERO)
                .totalOrders(orderRepository.count())
                .pendingOrders(0)
                .totalUsers(userRepository.count())
                .totalProducts(productRepository.count())
                .lowStockProducts(productRepository.findAll()
                        .stream()
                        .filter(p -> p.getStockQuantity() < 10)
                        .count())
                .revenueChart(chart)
                .topProducts(productRepository.findAll(PageRequest.of(0, 5,
                        org.springframework.data.domain.Sort.by("soldCount").descending()))
                        .getContent().stream().map(productService::toResponse).collect(Collectors.toList()))
                .build();
    }
}
