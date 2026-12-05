package com.estudosjava.course.repositories;

import com.estudosjava.course.entities.Category;
import com.estudosjava.course.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {



}
