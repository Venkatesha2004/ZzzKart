package com.digital.app.userrepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digital.app.entites.Category;
import java.util.Optional;


public interface CategoryRepository extends JpaRepository<Category, Integer> {
Optional<Category> findByCategoryName(String categoryName);
}
