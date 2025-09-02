package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Writings;
import com.example.learnenglish.Service.WritingsService;
import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/writings")
@RequiredArgsConstructor
public class WritingsController {
    @Autowired
    private final WritingsService writingsService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllWritings() {
        return ResponseEntity.ok(writingsService.GetAllFeedback());
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getDetailWritings(@PathVariable int id) {
        return ResponseEntity.ok(writingsService.GetDetailWritingById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addWritings(@RequestBody Writings writings) {
        return ResponseEntity.ok(writingsService.AddWriting(writings));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateWritings(@PathVariable int id,@RequestBody Writings writings) {
        return ResponseEntity.ok(writingsService.UpdateWriting(id,writings));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteWritings(@PathVariable int id) {
        return ResponseEntity.ok(writingsService.DeleteWriting(id));
    }
}


