package com.thucphamsach.backend_ecommerce.repository;

import com.thucphamsach.backend_ecommerce.enity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {

    @Query("{ 'categoryId': ?0, 'isActive': true }")
    Page<Product> findByCategoryId(String categoryId, Pageable pageable);

    @Query("{ 'isActive': true }")
    Page<Product> findByIsActiveTrue(Pageable pageable);

    List<Product> findByIsFeaturedTrueAndIsActiveTrue();

    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'isActive': true }")
    Page<Product> searchByName(String keyword, Pageable pageable);

    long countByCategoryId(String categoryId);
}
