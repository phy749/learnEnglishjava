package com.example.learnenglish.Repository;

import com.example.learnenglish.Entity.Categories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriesRepository extends JpaRepository<Categories,Integer> {
    Boolean existsByName(String categoryName);
}
