package com.example.learnenglish.Repository;

import com.example.learnenglish.Entity.Writing_Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface WritingFeedbackRepository extends JpaRepository<Writing_Feedback,Integer> {
    
}
