package com.hilaleyn.vocabulary_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="word_meanings")
public class WordMeaning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String turkishMeaning;

    @Column
    private String englishDescription;


    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;
}
