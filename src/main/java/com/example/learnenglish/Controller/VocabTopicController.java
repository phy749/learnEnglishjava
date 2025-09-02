package com.example.learnenglish.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Vocab_topics;
import com.example.learnenglish.Service.VocabTopicService;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/v1/vocab-topics")
@RequiredArgsConstructor
public class VocabTopicController {
    @Autowired
    private final VocabTopicService vocabTopicService;

    @GetMapping("getall")
    public ResponseEntity<Response> getAllTopics() {
        return ResponseEntity.ok(vocabTopicService.GetAllVocabTopic());
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<Response> getdetailVocabTopic(@PathVariable int id) {
        return ResponseEntity.ok(vocabTopicService.GetDetailVocabTopicById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addVocabTopic(@RequestBody Vocab_topics vTopics) {
        return ResponseEntity.ok(vocabTopicService.AddVocabTopic(vTopics));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateVocabTopic(@PathVariable int id,@RequestBody Vocab_topics vTopics) {
        return ResponseEntity.ok(vocabTopicService.UpdateVocabTopic(id,vTopics));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteVocabTopic(@PathVariable int id) {
        return ResponseEntity.ok(vocabTopicService.DeleteVocabTopic(id));
    }
    
    

}


