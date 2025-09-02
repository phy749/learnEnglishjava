package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Vocabulary;
import com.example.learnenglish.Service.VocabularyService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/vocabulary")
@RequiredArgsConstructor
public class VocabularyController {
    @Autowired
    private final VocabularyService vocabularyService;

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllVocabulary() {
        return ResponseEntity.ok(vocabularyService.GetAllVocabulary());
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getDetailVocabulary(@PathVariable int id) {
        return ResponseEntity.ok(vocabularyService.GetDetailVocabularyById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addVocabulary(@RequestBody Vocabulary vocabulary) {
        return ResponseEntity.ok(vocabularyService.AddVocabulary(vocabulary));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updatevocabulary(@PathVariable int id,@RequestBody Vocabulary vocabulary) {
        return ResponseEntity.ok(vocabularyService.UpdateVocabulary(id,vocabulary));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteVocabulary(@PathVariable int id) {
        return ResponseEntity.ok(vocabularyService.DeleteVocabulary(id));
    }
    // @GetMapping("/detail/{id}")
    // public ResponseEntity<Response> getDetailVocabulary(@RequestParam int id) {
    //     return ResponseEntity.ok(vocabularyService.GetDetailVocabularyById(id));
    // }
    
    
}


