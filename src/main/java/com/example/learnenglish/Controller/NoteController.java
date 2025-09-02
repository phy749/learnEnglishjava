package com.example.learnenglish.Controller;

import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.IService.INoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learnenglish.Entity.Notes;
@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class NoteController {
    
    @Autowired
    private final INoteService noteService;
    
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Response> getNotesByCategory(@PathVariable int categoryId) {
        return ResponseEntity.ok(noteService.GetDetailNotebyCategory(categoryId));
    }
    @GetMapping("/detail/{noteid}")
    public ResponseEntity<Response> getNoteById(@PathVariable int noteid) {
        return ResponseEntity.ok(noteService.GetDetailNoteById(noteid));
    }
    @PostMapping("/add")
    public ResponseEntity<Response> addNote(@RequestBody Notes note) {
        return ResponseEntity.ok(noteService.AddNote(note));
    }
    @GetMapping("/getall")
    public ResponseEntity<Response> getAllNote(){
        return ResponseEntity.ok(noteService.GetAllNote());
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateNote(@PathVariable int id, @RequestBody Notes note) {
        return ResponseEntity.ok(noteService.UpdateNote(id, note));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteNote(@PathVariable int id){
        return ResponseEntity.ok(noteService.DeleteNote(id));
    }
}
