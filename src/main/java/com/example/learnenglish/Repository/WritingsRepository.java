package com.example.learnenglish.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.learnenglish.Entity.Writings;

public interface WritingsRepository extends JpaRepository<Writings,Integer> {
    
}
