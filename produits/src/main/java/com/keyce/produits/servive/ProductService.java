package com.keyce.produits.servive;

import com.keyce.produits.entity.Product;
import com.keyce.produits.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll(){
        return productRepository.findAll();
    }
    public Product save(Product product){
        return productRepository.save(product);
    }
    public Optional<Product> getById(Long id){
        return productRepository.findById(id);
    }
}
