package com.example.learnenglish.Contant;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import com.example.learnenglish.Entity.Categories;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum ErrorCode {
    NOTE_NOT_EXISTED(1000, "Note not existed", HttpStatus.NOT_FOUND),
    CATEGORY_NOT_EXISTED(2000, "Category not existed", HttpStatus.NOT_FOUND),
    CATEGORY_DELETED(2001, "Category deleted", HttpStatus.OK),
    CATEGORY_ALREADY_EXISTED(2002, "Category already existed", HttpStatus.BAD_REQUEST),
    VOCABULARY_NOT_EXISTED(3000, "Vocabulary not existed", HttpStatus.NOT_FOUND),
    QIZZS_NOT_EXISTED(4000, "Quizzs not existed", HttpStatus.NOT_FOUND),
    DELETE_SUCCESS(5000, "Delete success", HttpStatus.OK,Categories.class),
    UPDATE_SUCCESS(5001, "Update success", HttpStatus.OK,Categories.class),
    ADD_SUCCESS(5002, "Add success", HttpStatus.OK,Categories.class),
    QIZZS_ANSWERS_NOT_EXISTED(6000, "Quizz answers not existed", HttpStatus.NOT_FOUND);
    int code;
    String message;
    HttpStatus httpStatus;
    Class<?> dataClass;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
        this.dataClass = null;
    }
    
    ErrorCode(int code, String message, HttpStatus httpStatus, Class<?> dataClass) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
        this.dataClass = dataClass;
    }
    
}
