package com.mallesh.inventory.service;

import com.mallesh.inventory.entity.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    Product saveProduct(Product product);

    List<Product> getAllProducts();

    Optional<Product> getProductById(int productId);

    void deleteProduct(int productId);
}


