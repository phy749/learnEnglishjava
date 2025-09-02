package com.example.learnenglish.Repository;

import com.example.learnenglish.Entity.Notes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Notes, Integer> {
    List<Notes> findByCategory_CategoryId(int categoryId);
    List<Notes> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);
}
