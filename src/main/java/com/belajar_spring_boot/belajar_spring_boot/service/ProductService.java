package com.belajar_spring_boot.belajar_spring_boot.service;

import com.belajar_spring_boot.belajar_spring_boot.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> findAll();
    Product findById(Long id);
    Product create(Product product);
    Product update(Long id, Product req);
    void delete(Long id);
}
