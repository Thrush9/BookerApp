package com.application.booker.service;

import com.application.booker.entity.Product;
import com.application.booker.model.ProductDTO;

import java.util.List;

public interface ProductService {

    Product saveProduct(ProductDTO productDTO);

    List<Product> fetchAllProducts();

    List<Product> fetchProductsByIds(List<String> Ids);
}
