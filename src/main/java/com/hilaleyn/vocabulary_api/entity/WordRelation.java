package com.hilaleyn.vocabulary_api.entity;

import com.hilaleyn.vocabulary_api.entity.enums.WordRelationType;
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
@Table(name="word_relations")
public class WordRelation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    private WordRelationType relationType;

    @ManyToOne
    @JoinColumn(name = "word_id_1")
    private Word firstWord;

    @ManyToOne
    @JoinColumn(name = "word_id_2")
    private Word secondWord;

}

