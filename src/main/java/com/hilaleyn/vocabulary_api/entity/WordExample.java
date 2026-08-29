package com.hilaleyn.vocabulary_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hilaleyn.vocabulary_api.entity.enums.ExampleType;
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

    @Enumerated(EnumType.STRING)
    private ExampleType exampleType;

    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;
}
