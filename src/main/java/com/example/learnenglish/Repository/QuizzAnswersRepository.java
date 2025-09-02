package com.example.learnenglish.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.learnenglish.Entity.Quizz_Answers;

public interface QuizzAnswersRepository extends JpaRepository<Quizz_Answers,Integer>{

    
}