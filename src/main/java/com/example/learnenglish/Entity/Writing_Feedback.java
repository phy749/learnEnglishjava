package com.example.learnenglish.Entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;


@Entity
@Table(name = "writing_feedback")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Writing_Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feedback_id")
    private int feedbackId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "writing_id", nullable = false, foreignKey = @ForeignKey(name = "writing_feedback_ibfk_1"))
    @JsonBackReference
    private Writings writing;

    @Column(name = "feedback_text", nullable = false, columnDefinition = "TEXT")
    private String feedbackText;

    @Column(name = "suggestion", columnDefinition = "TEXT")
    private String suggestion;

    @Column(name = "score", nullable = false)
    private int score;

    @Column(name = "grammar_errors", nullable = false, columnDefinition = "TEXT")
    private String grammarErrors;

    @Column(name = "vocabulary_errors", nullable = false, columnDefinition = "TEXT")
    private String vocabulayryErrors;
}
