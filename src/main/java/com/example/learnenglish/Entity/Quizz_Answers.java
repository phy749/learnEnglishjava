package com.example.learnenglish.Entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Entity
@Table(name = "quiz_answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Quizz_Answers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "answer_id")
    private int Answersid;

    @ManyToOne(fetch = FetchType.LAZY) // Mỗi answer thuộc về 1 quiz
    @JoinColumn(name = "quiz_id", nullable = false, foreignKey = @ForeignKey(name = "quiz_answers_ibfk_1"))
    @JsonIgnore
    private Quizzes quizzsid;

    @Column(name = "answer_text", nullable = false, columnDefinition = "TEXT")
    private String answertext;

    @Column(name = "is_correct", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    @Builder.Default
    private Boolean iscorrect = false;

    @Column(name = "match_pair", columnDefinition = "TEXT")
    private String matchpair;
}
