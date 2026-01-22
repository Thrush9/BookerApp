package com.application.booker.repository;

import com.application.booker.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends MongoRepository<Order,String> {

    List<Order> findByStatus(String status);

    List<Order> findByOrderByQuantityDesc();

    List<Order> findByPriceGreaterThan(double price);

    @Query("{ 'status': ?0 ,'price': { $gte: ?1 }}")
    List<Order> findOrdersByStatusAndPriceGraterThan(String status, double price);

    List<Order> findByAddressCity(String city);
}
