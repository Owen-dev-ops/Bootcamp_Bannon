package org.videogamestoreapi.service;

import org.springframework.stereotype.Service;
import org.videogamestoreapi.models.Product;
import org.videogamestoreapi.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    public List<Product> search(Integer categoryId, BigDecimal minPrice, BigDecimal maxPrice, String subCategory, Boolean featured)
    {
        List<Product> products = categoryId != null
                ? productRepository.findByCategoryId(categoryId)
                : productRepository.findAll();

        return products.stream()
                       .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
                       .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
                       .filter(p -> subCategory == null || subCategory.equalsIgnoreCase(p.getSubCategory()))
                       .filter(p -> featured == null || !featured || Boolean.TRUE.equals(p.isFeatured()))
                       .toList();
    }

    public List<Product> listByCategoryId(int categoryId)
    {
        return productRepository.findByCategoryId(categoryId);
    }

    public Product getById(int productId)
    {
        return productRepository.findById(productId).orElse(null);
    }

    public Product create(Product product)
    {
        product.setProductId(0);
        return productRepository.save(product);
    }

    public Product update(int productId, Product product)
    {
        Product existing = productRepository.findById(productId).orElseThrow();
        if(product.getName() != null) existing.setName(product.getName());
        if(product.getPrice() != null) existing.setPrice(product.getPrice());
        if(product.getCategoryId() != null) existing.setCategoryId(product.getCategoryId());
        if(product.getDescription() != null) existing.setDescription(product.getDescription());
        if(product.getSubCategory() != null) existing.setSubCategory(product.getSubCategory());
        if(product.getStock() != null) existing.setStock(product.getStock());
        if(product.isFeatured() != null) existing.setFeatured(product.isFeatured());
        if(product.getImageUrl() != null) existing.setImageUrl(product.getImageUrl());
        productRepository.save(existing);
        return existing;
    }

    public void delete(int productId)
    {
        productRepository.deleteById(productId);
    }
}
