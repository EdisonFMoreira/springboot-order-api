package com.estudosjava.course.repositories;

import com.estudosjava.course.entities.Category;
import com.estudosjava.course.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {



}
