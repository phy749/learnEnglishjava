package com.example.learnenglish.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vocab_topics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vocab_topics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "topic_id")
    private int topicId;

    @Column(name = "topic_name", nullable = false)
    private String topicName;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;
}
