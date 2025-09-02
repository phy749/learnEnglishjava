package com.example.learnenglish.Service;

import lombok.RequiredArgsConstructor;

import java.security.PublicKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.learnenglish.Entity.Categories;
import java.util.*;
import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.AddCategoryRequest;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Repository.CategoriesRepository;
@Service
@RequiredArgsConstructor
public class CategoriesService {
    
    private final CategoriesRepository categoriesRepository;
    
    public Response GetAllCategory(){
        List<Categories> categories = categoriesRepository.findAll();
        if (categories.isEmpty()) {
            return Response.builder()
                            .status(false)
                            .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                            .build();
        }
        return Response.builder()
                        .status(true)
                        .message(categories)
                        .build();
    }
    public Response GetDetailCategoryById(int id){
        Categories category = categoriesRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        return Response.builder()
                        .status(true)
                        .message(category)
                        .build();
    }
    public Response AddCategory(AddCategoryRequest addCategoryRequest){

        if (categoriesRepository.existsByName(addCategoryRequest.getName())) {
            return Response.builder()
                            .status(false)
                            .message(new AppException(ErrorCode.CATEGORY_ALREADY_EXISTED))
                            .build();
        }
        Categories category =  new Categories();
        category.setName(addCategoryRequest.getName());
        categoriesRepository.save(category);
        return Response.builder()
                        .status(true)
                        .message(Map.of("Code", ErrorCode.ADD_SUCCESS, "data", category))
                        .build();
    }
    public Response UpdateCategory(int id,Categories categories){
        Categories category =  categoriesRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        if (id != category.getCategoryId()) {
            return Response.builder()
                            .status(false)
                            .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                            .build();
        }
                category.setName(categories.getName());
        categoriesRepository.save(category);
        return Response.builder()
                        .status(true)
                        .message(Map.of("Code", ErrorCode.UPDATE_SUCCESS, "data", category))
                        .build();
    }

    public Response DeleteCategory(int id){
        Categories category =  categoriesRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        categoriesRepository.delete(category);
        return Response.builder()
                        .status(true)
                        .message(Map.of("Code", ErrorCode.DELETE_SUCCESS, "data", category))
                        .build();
    }
}
