package com.datsneaker.service;

import com.datsneaker.entity.Product;
import com.datsneaker.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }
    public List<Product> all() { return repository.findAll(); }
    public List<Product> featured() { return repository.findByFeaturedTrue(); }
    public Product get(Long id) { return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm")); }
    public List<Product> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return all();
        return repository.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(keyword, keyword);
    }
    public Product save(Product product) { return repository.save(product); }
    public void delete(Long id) { repository.deleteById(id); }
}
