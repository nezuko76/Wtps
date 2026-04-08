package com.thucphamsach.backend_ecommerce.repository;

import com.thucphamsach.backend_ecommerce.enity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByProductIdAndVisibleTrue(String productId);
    Page<Review> findAll(Pageable pageable);

    @Aggregation(pipeline = {
        "{ $match: { productId: ?0, visible: true } }",
        "{ $group: { _id: null, avg: { $avg: '$rating' }, count: { $sum: 1 } } }"
    })
    RatingStats getProductRatingStats(String productId);

    interface RatingStats {
        double getAvg();
        long getCount();
    }
}
