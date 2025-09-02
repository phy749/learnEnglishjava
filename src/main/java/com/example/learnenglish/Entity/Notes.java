package com.example.learnenglish.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "notes")
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "note_id")
    private int noteId;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false, foreignKey = @ForeignKey(name = "fk_category"))
    private Categories category;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "structure", length = 255)
    private String structure;

    @Column(name = "usage", columnDefinition = "json")
    private String usage;

    @Column(name = "signs", length = 255)
    private String signs;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

}
