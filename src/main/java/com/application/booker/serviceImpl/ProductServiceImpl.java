package com.application.booker.serviceImpl;

import com.application.booker.entity.Product;
import com.application.booker.model.ProductDTO;
import com.application.booker.repository.ProductRepository;
import com.application.booker.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public Product saveProduct(ProductDTO productDTO) {
        Product newProduct = objectMapper.convertValue(productDTO,Product.class);
        return productRepository.save(newProduct);
    }

    @Override
    public List<Product> fetchAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> fetchProductsByIds(List<String> Ids) {
        return productRepository.findByIds(Ids);
    }
}
