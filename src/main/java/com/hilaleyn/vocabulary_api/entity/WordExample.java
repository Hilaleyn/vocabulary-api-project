package com.hilaleyn.vocabulary_api.entity;

import jakarta.persistence.*;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="word_examples")
public class WordExample {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String exampleSentence;

    @Column
    private String exampleSentenceTranslate;

    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;
}
