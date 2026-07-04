package com.suchitaSpringBoot.SpringBootCRUD_3.Service;

import com.suchitaSpringBoot.SpringBootCRUD_3.Entity.Product;
import com.suchitaSpringBoot.SpringBootCRUD_3.Exception.ResourceNotFoundException;
import com.suchitaSpringBoot.SpringBootCRUD_3.Repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private  final ProductRepo repo;

    public ProductService(ProductRepo repo){
        this.repo=repo;
    }
    public Product saveProduct(Product product){
        return repo.save(product);
    }
    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProductById(Long id){
        return repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id:" +id));
    }
    public Product updateProduct(Long id, Product product){
        Product existing= getProductById(id);
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());
        existing.setStock(product.getStock());

        return repo.save(existing);
    }

public void  deleteProduct(Long id) {
    Product product = getProductById(id);
    repo.delete(product);

}

}