package com.application.booker.service;

import com.application.booker.entity.Order;
import com.application.booker.model.OrderDTO;

import java.util.List;

public interface OrderService {

    Order saveOrder(OrderDTO orderDTO);

    List<Order> fetchAllOrders();

    void deleteOrderById(String id);

    List<Order> fetchOrdersByStatus(String status);

    List<Order> fetchOrdersByQuantityDesc();

    List<Order> fetchOrdersByPrice(double price);

    List<Order> fetchOrdersByStatusAndPrice(String status, double price);

    List<Order> fetchOrdersByAddressCity(String city);
}
