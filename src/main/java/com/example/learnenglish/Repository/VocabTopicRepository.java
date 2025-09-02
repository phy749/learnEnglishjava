package com.example.learnenglish.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import com.example.learnenglish.Entity.Vocabulary;
import com.example.learnenglish.Entity.Vocab_topics;

public interface VocabTopicRepository extends JpaRepository<Vocab_topics, Integer> {

}