package com.a2z.service;

import com.a2z.exception.ResourceNotFoundException;
import com.a2z.model.Product;
import com.a2z.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> getAllProducts(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findByIsActiveTrue(pageable);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public Page<Product> getProductsByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        return productRepository.findByCategoryIdAndIsActiveTrue(categoryId, pageable);
    }

    public Page<Product> searchProducts(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        return productRepository.search(query, pageable);
    }

    public Page<Product> filterProducts(Long categoryId, BigDecimal minPrice,
                                        BigDecimal maxPrice, BigDecimal minRating,
                                        int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findFiltered(categoryId, minPrice, maxPrice, minRating, pageable);
    }

    public List<Product> getRelatedProducts(Long productId) {
        Product product = getProductById(productId);
        return productRepository.findTop8ByCategoryIdAndIsActiveTrueAndIdNot(
                product.getCategoryId(), productId);
    }

    public List<Product> getTopRated(int limit) {
        return productRepository.findTopRated(PageRequest.of(0, limit));
    }

    public List<Product> getTopDeals(int limit) {
        return productRepository.findTopDeals(PageRequest.of(0, limit));
    }

    public List<String> getSearchSuggestions(String query) {
        return productRepository.findProductNameSuggestions(query, PageRequest.of(0, 8));
    }

    // Admin methods
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product product = getProductById(id);
        product.setName(updated.getName());
        product.setDescription(updated.getDescription());
        product.setPrice(updated.getPrice());
        product.setMrp(updated.getMrp());
        product.setStock(updated.getStock());
        product.setCategoryId(updated.getCategoryId());
        product.setImageUrl(updated.getImageUrl());
        product.setBrand(updated.getBrand());
        product.setIsActive(updated.getIsActive());
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setIsActive(false); // Soft delete
        productRepository.save(product);
    }
}
