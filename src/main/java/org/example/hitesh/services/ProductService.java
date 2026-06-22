package org.example.hitesh.services;

import lombok.RequiredArgsConstructor;
import org.example.hitesh.entities.Product;
import org.example.hitesh.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Product updateProduct(Long id,Product product){
        Product updatedProduct = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        updatedProduct.setName(product.getName());
        updatedProduct.setCategory(product.getCategory());
        updatedProduct.setPrice(product.getPrice());
        updatedProduct.setDescription(product.getDescription());
        updatedProduct.setStockQuantity(product.getStockQuantity());
        return productRepository.save(updatedProduct);
    }

    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
    }

    public void deleteProductById(Long id){
        productRepository.deleteById(id);
    }
}
