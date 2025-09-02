package com.example.learnenglish.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.learnenglish.Entity.Quizzes;
public interface QuizzesRepository extends JpaRepository<Quizzes,Integer>{

    
}