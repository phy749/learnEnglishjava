package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Quizz_Answers;
import com.example.learnenglish.Service.QuizzesAnswersService;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/v1/quiz-answers")
@RequiredArgsConstructor
public class QuizzesAnswersController {
    @Autowired
    private final QuizzesAnswersService quizzesAnswersService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllQuizAnswers() {
        return ResponseEntity.ok(quizzesAnswersService.GetAllQuizzsAnswers());
    }
    @GetMapping("/getdetail/{id}")
    public ResponseEntity<Response> getDetailQuizAnswers(@PathVariable int id) {
        return ResponseEntity.ok(quizzesAnswersService.GetDetailQuizzAnswersById(id));
    }
    @PutMapping("update/{id}")
    public ResponseEntity<Response> updateQuizzsAnswers(@PathVariable int id, @RequestBody Quizz_Answers quizz_Answers){
        return ResponseEntity.ok(quizzesAnswersService.UpdateQuizzAnswers(id, quizz_Answers));
    }
    @PostMapping("/add")
    public ResponseEntity addQuizzsAnswers(@RequestBody Quizz_Answers quizz_Answers) {
        return ResponseEntity.ok(quizzesAnswersService.AddQuizzAnswers(quizz_Answers));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteQuizzsAnswers(@PathVariable int id){
        return ResponseEntity.ok(quizzesAnswersService.DeleteQuizzsAnswers(id));
    }
    
    
}


