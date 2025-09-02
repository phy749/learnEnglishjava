package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Writing_Feedback;
import com.example.learnenglish.Service.WritingFeedbackService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/writing-feedback")
@RequiredArgsConstructor
public class WritingFeedbackController {
    @Autowired
    private final WritingFeedbackService writingFeedbackService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllFeedback() {
        return ResponseEntity.ok(writingFeedbackService.GetAllFeedback());
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getDetailFeedback(@PathVariable int id) {
        return ResponseEntity.ok(writingFeedbackService.GetDetailFeedbackById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addFeedback(@RequestBody Writing_Feedback feedback) {    
        return ResponseEntity.ok(writingFeedbackService.AddFeedback(feedback));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateFeeddback(@PathVariable int id, @RequestBody Writing_Feedback feedback) {
        return ResponseEntity.ok(writingFeedbackService.UpdateFeedback(id, feedback));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteFeedback(@PathVariable int id){
        return ResponseEntity.ok(writingFeedbackService.DeleteFeedback(id));
    }
    

}


