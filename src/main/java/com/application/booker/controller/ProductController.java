package com.application.booker.controller;

import com.application.booker.entity.Order;
import com.application.booker.entity.Product;
import com.application.booker.model.OrderDTO;
import com.application.booker.model.ProductDTO;
import com.application.booker.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping()
    public ResponseEntity<?> saveProduct(@RequestBody ProductDTO productDTO) {
        Product savedProduct = productService.saveProduct(productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllProducts() {
        List<Product> productList = productService.fetchAllProducts();
        return new ResponseEntity<>(productList, HttpStatus.OK);
    }

    @GetMapping("/getProducts")
    public ResponseEntity<?> getProductsByIds(@RequestParam List<String> values) {
        List<Product> productList = productService.fetchProductsByIds(values);
        return new ResponseEntity<>(productList, HttpStatus.OK);
    }
}
