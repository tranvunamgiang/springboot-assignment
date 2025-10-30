package com.t2404e.springassignment.repository;

import com.t2404e.springassignment.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

