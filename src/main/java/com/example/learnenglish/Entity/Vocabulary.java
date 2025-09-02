package com.example.learnenglish.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vocabulary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vocabulary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vocab_id")
    private int vocabId;

    @Column(name = "word", nullable = false, length = 100)
    private String word;

    @Column(name = "meaning", nullable = false, length = 255)
    private String meaning;

    @Column(name = "example_sentence", columnDefinition = "TEXT")
    private String exampleSentence;

    @Column(name = "pronunciation", length = 100)
    private String pronunciation;

    @Column(name = "audio_url", length = 500)
    private String audioUrl;

    @ManyToOne
    @JoinColumn(name = "topic_id", nullable = false, foreignKey = @ForeignKey(name = "fk_vocab_topic"))
    private Vocab_topics topic;

    @Column(name = "is_learn", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private Boolean IsLearn = false;

}
