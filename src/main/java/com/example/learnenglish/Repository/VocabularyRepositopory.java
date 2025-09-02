package com.example.learnenglish.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.learnenglish.Entity.Vocabulary;

public interface VocabularyRepositopory extends JpaRepository<Vocabulary,Integer>{
    Optional<Vocabulary> findByWord(String word);
    List<Vocabulary> findByTopic_TopicId(int topicId);
    List<Vocabulary> findByWordContainingIgnoreCase(String query);
}
