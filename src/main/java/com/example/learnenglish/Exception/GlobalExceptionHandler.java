package com.example.learnenglish.Exception;

import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.dao.EmptyResultDataAccessException;
import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<Response> handleAppException(AppException ex) {
        ErrorCode code = ex.getErrorCode();
        return ResponseEntity.status(code.getHttpStatus())
                .body(Response.builder()
                        .status(false)
                        .message(ex.getMessage())
                        .build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .orElse("Validation error");
        return ResponseEntity.badRequest()
                .body(Response.builder()
                        .status(false)
                        .message(msg)
                        .build());
    }

    // Bắt lỗi khi ID không phải là số nguyên
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Response> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String msg = "Tham số '" + ex.getName() + "' phải là " + ex.getRequiredType().getSimpleName();
        return ResponseEntity.badRequest()
                .body(Response.builder()
                        .status(false)
                        .message(msg)
                        .build());
    }

    // Bắt lỗi khi thiếu tham số path
    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<Response> handleMissingPathVariable(MissingPathVariableException ex) {
        String msg = "Thiếu tham số bắt buộc: " + ex.getVariableName();
        return ResponseEntity.badRequest()
                .body(Response.builder()
                        .status(false)
                        .message(msg)
                        .build());
    }

    // Bắt lỗi khi request body không đúng format
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Response> handleMessageNotReadable(HttpMessageNotReadableException ex) {
        String msg = "Dữ liệu đầu vào không đúng format";
        return ResponseEntity.badRequest()
                .body(Response.builder()
                        .status(false)
                        .message(msg)
                        .build());
    }

    // Bắt lỗi khi ID không tồn tại (JPA)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Response> handleEntityNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(404)
                .body(Response.builder()
                        .status(false)
                        .message("Không tìm thấy dữ liệu với ID đã cung cấp")
                        .build());
    }

    // Bắt lỗi khi xóa ID không tồn tại
    @ExceptionHandler(EmptyResultDataAccessException.class)
    public ResponseEntity<Response> handleEmptyResultDataAccess(EmptyResultDataAccessException ex) {
        return ResponseEntity.status(404)
                .body(Response.builder()
                        .status(false)
                        .message("Không thể xóa: ID không tồn tại")
                        .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleUnexpected(Exception ex) {
        return ResponseEntity.internalServerError()
                .body(Response.builder()
                        .status(false)
                        .message("Internal server error")
                        .build());
    }
}


