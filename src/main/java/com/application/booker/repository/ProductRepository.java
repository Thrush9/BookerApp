package com.application.booker.repository;

import com.application.booker.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product,String> {

    @Query("{ _id: { $in: ?0 } }")
    List<Product> findByIds(List<String> Ids);
}
