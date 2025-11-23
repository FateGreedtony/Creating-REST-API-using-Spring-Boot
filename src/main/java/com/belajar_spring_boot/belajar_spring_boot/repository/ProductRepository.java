package com.belajar_spring_boot.belajar_spring_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.belajar_spring_boot.belajar_spring_boot.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
