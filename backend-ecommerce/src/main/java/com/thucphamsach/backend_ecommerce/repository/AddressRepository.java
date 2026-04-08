package com.thucphamsach.backend_ecommerce.repository;

import com.thucphamsach.backend_ecommerce.enity.Address;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface AddressRepository extends MongoRepository<Address, String> {
    List<Address> findByUserIdOrderByIsDefaultDesc(String userId);
    Optional<Address> findByIdAndUserId(String id, String userId);
    Optional<Address> findByUserIdAndIsDefaultTrue(String userId);
}
