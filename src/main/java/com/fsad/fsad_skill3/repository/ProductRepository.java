package com.fsad.fsad_skill3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsad.fsad_skill3.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}