package com.app.ecom.service;

import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;
    public ProductResponse createProduct(ProductRequest productRequest) {
Product product = new Product();
updateProductFromRequest(product, productRequest);
Product savedProduct = productRepository.save(product);
return mapToProductResponse(savedProduct);
    }

    public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
        return productRepository.findById(id).map((existingUser)->{
            updateProductFromRequest(existingUser, productRequest);
            Product savedProduct = productRepository.save(existingUser);
            return mapToProductResponse(savedProduct);
        });
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findByActiveTrue();
        return products.stream().map(this::mapToProductResponse).toList();
    }

    public boolean deleteProduct(Long id) {
        return productRepository.findById(id).map((p)->{
            p.setActive(false);
            productRepository.save(p);
            return true;
        }).orElse(false);
    }

public List<ProductResponse> searchProducts(String keyword){
        return productRepository.searchProducts(keyword).stream().map(this::mapToProductResponse).collect(Collectors.toList());
}

    private ProductResponse mapToProductResponse(Product savedProduct) {
        ProductResponse productResponse = new ProductResponse(savedProduct.getId(),savedProduct.getName(),savedProduct.getDescription(),savedProduct.getPrice(),savedProduct.getStockQuantity(),savedProduct.getCategory(),savedProduct.getImageUrl(),savedProduct.getActive()); // implemented dTO with record

//        productResponse.category(savedProduct.getCategory());
//        productResponse.description(savedProduct.getDescription());
//        productResponse.setName(savedProduct.getName());
//        productResponse.setId(savedProduct.getId());
//        productResponse.setPrice(savedProduct.getPrice());
//        productResponse.setActive(savedProduct.getActive());
//        productResponse.setImageUrl(savedProduct.getImageUrl());
//        productResponse.setStockQuantity(savedProduct.getStockQuantity());
        return productResponse;
    }

    private void updateProductFromRequest(Product product, ProductRequest productRequest) {
        product.setCategory(productRequest.getCategory());
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setImageUrl(productRequest.getImageUrl());
        product.setStockQuantity(productRequest.getStockQuantity());
    }



}
