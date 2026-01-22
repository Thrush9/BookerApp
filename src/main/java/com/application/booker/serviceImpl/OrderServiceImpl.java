package com.application.booker.serviceImpl;

import com.application.booker.entity.Address;
import com.application.booker.entity.Order;
import com.application.booker.entity.Product;
import com.application.booker.model.AddressDTO;
import com.application.booker.model.OrderDTO;
import com.application.booker.repository.OrderRepository;
import com.application.booker.repository.ProductRepository;
import com.application.booker.service.OrderService;
import com.application.booker.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;


@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;



    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public Order saveOrder(OrderDTO orderDTO) {
        System.out.println(orderDTO.toString());
        Order newOrder = new Order();
        newOrder.setStatus(orderDTO.getStatus());
        newOrder.setQuantity(orderDTO.getQuantity());
        newOrder.setPrice(orderDTO.getPrice());

        // Adding Address Object
        AddressDTO addressDTO = orderDTO.getAddress();
        Address newAddress = new Address(addressDTO.getAddressLine(), addressDTO.getAddressArea(), addressDTO.getCity(), addressDTO.getState(), addressDTO.getZipcode());
        newOrder.setAddress(newAddress);

        //Adding Products Reference
        List<String> productIds = orderDTO.getProducts();
        List<Product> productList = productService.fetchProductsByIds(productIds);
        newOrder.setProducts(productList);

        return orderRepository.save(newOrder);
    }

    @Override
    public List<Order> fetchAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public void deleteOrderById(String id) {
        orderRepository.deleteById(id);
    }

    @Override
    public List<Order> fetchOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    @Override
    public List<Order> fetchOrdersByQuantityDesc() {
        return orderRepository.findByOrderByQuantityDesc();
    }

    @Override
    public List<Order> fetchOrdersByPrice(double price) {
        return orderRepository.findByPriceGreaterThan(price);
    }

    @Override
    public List<Order> fetchOrdersByStatusAndPrice(String status, double price) {
        return orderRepository.findOrdersByStatusAndPriceGraterThan(status,price);
    }

    @Override
    public List<Order> fetchOrdersByAddressCity(String city) {
        return orderRepository.findByAddressCity(city);
    }
}
