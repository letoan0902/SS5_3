package org.example.ss05_4.service;

import org.example.ss05_4.entity.Product;
import org.example.ss05_4.exception.ResourceNotFoundException;
import org.example.ss05_4.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy product với id = " + id));
    }

    public Product create(Product product) {
        product.setId(null);
        return repository.save(product);
    }

    public Product updateFull(Long id, Product product) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy product với id = " + id);
        }
        product.setId(id);
        return repository.save(product);
    }

    public Product updatePartial(Long id, Map<String, Object> updates) {
        Product product = findById(id);
        updates.forEach((key, value) -> {
            switch (key) {
                case "name" -> {
                    if (value == null || value.toString().isBlank()) {
                        throw new IllegalArgumentException("name không được rỗng");
                    }
                    product.setName(value.toString());
                }
                case "price" -> {
                    double price = Double.parseDouble(value.toString());
                    if (price <= 0) {
                        throw new IllegalArgumentException("price phải lớn hơn 0");
                    }
                    product.setPrice(price);
                }
                default -> throw new IllegalArgumentException("Trường không hợp lệ: " + key);
            }
        });
        return repository.save(product);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy product với id = " + id);
        }
        repository.deleteById(id);
    }
}
