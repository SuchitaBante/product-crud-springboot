package com.suchitaSpringBoot.SpringBootCRUD_3.Repo;


import com.suchitaSpringBoot.SpringBootCRUD_3.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {
}
