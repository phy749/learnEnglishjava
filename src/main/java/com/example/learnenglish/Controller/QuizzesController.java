package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Service.QizzesService;
import com.example.learnenglish.Entity.Quizzes;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/quizzes")
@RequiredArgsConstructor
public class QuizzesController {
    @Autowired
    private final QizzesService quizzesService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllQuizzes() {
        return ResponseEntity.ok(quizzesService.GetAllQuizzs());
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getDetailQuizzes(@PathVariable int id) {
        return ResponseEntity.ok(quizzesService.GetDetailQuizzById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addQuizzes(@RequestBody Quizzes addQuizzes) {
        return ResponseEntity.ok(quizzesService.AddQuizz(addQuizzes));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateQuizzes(@PathVariable int id, @RequestBody Quizzes updateQuizzes) {
        return ResponseEntity.ok(quizzesService.UpdateQuizz(id, updateQuizzes));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteQuizzes(@PathVariable int id){
        return ResponseEntity.ok(quizzesService.DeleteQuizz(id));
    }
    
    
}


