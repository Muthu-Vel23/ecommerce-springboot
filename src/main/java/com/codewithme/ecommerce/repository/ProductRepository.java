package com.codewithme.ecommerce.repository;

import com.codewithme.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository gives you save, findAll, findById, delete — for free!
}