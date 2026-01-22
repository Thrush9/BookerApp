package com.application.booker.controller;

import com.application.booker.entity.Order;
import com.application.booker.model.OrderDTO;
import com.application.booker.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping()
    public ResponseEntity<?> saveOrder(@RequestBody OrderDTO orderDTO) {
        Order savedOrder = orderService.saveOrder(orderDTO);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllOrders() {
        List<Order> savedOrder = orderService.fetchAllOrders();
        return new ResponseEntity<>(savedOrder, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteOrderBy(@PathVariable("id") String id) {
        orderService.deleteOrderById(id);
        return new ResponseEntity<>("Deleted Order Id ::: " + id, HttpStatus.OK);
    }

    @GetMapping("/getOrders/{status}")
    public ResponseEntity<?> getOrdersByStatus(@PathVariable("status") String status) {
        List<Order> orderList = orderService.fetchOrdersByStatus(status);
        return new ResponseEntity<>(orderList, HttpStatus.OK);
    }

    @GetMapping("/getOrdersByQuantity")
    public ResponseEntity<?> getOrdersByQuantity() {
        List<Order> orderList = orderService.fetchOrdersByQuantityDesc();
        return new ResponseEntity<>(orderList, HttpStatus.OK);
    }

    @GetMapping("/getOrdersByPrice/{price}")
    public ResponseEntity<?> getOrdersByPrice(@PathVariable("price") double price) {
        List<Order> orderList = orderService.fetchOrdersByPrice(price);
        return new ResponseEntity<>(orderList, HttpStatus.OK);
    }

    @GetMapping("/getOrdersByStatusAndPrice/{status}/{price}")
    public ResponseEntity<?> getOrdersByStatusAndPrice(@PathVariable("status") String status, @PathVariable("price") double price) {
        List<Order> orderList = orderService.fetchOrdersByStatusAndPrice(status, price);
        return new ResponseEntity<>(orderList, HttpStatus.OK);
    }

    @GetMapping("/getOrdersByCity/{city}")
    public ResponseEntity<?> getOrdersByCity(@PathVariable("city") String city) {
        List<Order> orderList = orderService.fetchOrdersByAddressCity(city);
        return new ResponseEntity<>(orderList, HttpStatus.OK);
    }
}
