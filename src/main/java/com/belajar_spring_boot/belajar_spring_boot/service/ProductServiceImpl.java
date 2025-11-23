package com.belajar_spring_boot.belajar_spring_boot.service;

import com.belajar_spring_boot.belajar_spring_boot.model.Product;
import com.belajar_spring_boot.belajar_spring_boot.repository.ProductRepository;
import com.belajar_spring_boot.belajar_spring_boot.exception.ProductNotFoundException;
import com.belajar_spring_boot.belajar_spring_boot.exception.InvalidProductException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Product> findAll() {
        return repo.findAll();
    }

    @Override
    public Product findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public Product create(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new InvalidProductException("Product name is required and cannot be blank");
        }
        
        if (product.getQuantity() == null) {
            throw new InvalidProductException("Product quantity is required");
        }
        if (product.getQuantity() < 0) {
            throw new InvalidProductException("Product quantity cannot be negative");
        }
        
        if (product.getPrice() == null) {
            throw new InvalidProductException("Product price is required");
        }
        if (product.getPrice() < 0) {
            throw new InvalidProductException("Product price cannot be negative");
        }
        
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product req) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (req.getName() != null && !req.getName().isBlank()) {
            existing.setName(req.getName());
        }
        if (req.getQuantity() != null) {
            if (req.getQuantity() < 0) {
                throw new InvalidProductException("Product quantity must be 0 or greater");
            }
            existing.setQuantity(req.getQuantity());
        }
        if (req.getPrice() != null) {
            if (req.getPrice() < 0) {
                throw new InvalidProductException("Product price must be 0 or greater");
            }
            existing.setPrice(req.getPrice());
        }

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        repo.deleteById(id);
    }
}