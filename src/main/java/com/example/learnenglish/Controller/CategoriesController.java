package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Dto.AddCategoryRequest;
import com.example.learnenglish.Entity.Categories;
import com.example.learnenglish.Service.CategoriesService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoriesController {
    @Autowired
    private final CategoriesService categoriesService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllCategory() {
        return ResponseEntity.ok(categoriesService.GetAllCategory());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getCategoryById(@PathVariable int id) {
        return ResponseEntity.ok(categoriesService.GetDetailCategoryById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteCategory(@PathVariable int id) {
        return ResponseEntity.ok(categoriesService.DeleteCategory(id));
    }

    @PostMapping("/add")
    public ResponseEntity<Response> addCategory(@RequestBody AddCategoryRequest categories) {
        return ResponseEntity.ok(categoriesService.AddCategory(categories));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateCategory(@PathVariable int id, @RequestBody Categories categories) {
        return ResponseEntity.ok(categoriesService.UpdateCategory(id, categories));
    }
}


