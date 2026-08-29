package com.hilaleyn.vocabulary_api.entity;

import com.hilaleyn.vocabulary_api.entity.enums.WordPartOfSpeech;
import com.hilaleyn.vocabulary_api.entity.enums.WordProficiencyLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "words",indexes = {@Index(name = "index_proficiency_level", columnList = "proficiencyLevel"), @Index(name="index_part_of_speech", columnList = "partOfSpeech")})
//hem profiency aynı olanlar hem de partofspeech aynı olanlar şıklarda gelsin karşısına sqle daha çok çalışıpvburayı entegre etmeyi unutuma
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="english_word",unique = true)
    private String englishWord;

    @Column(name="pronunciation_url")
    private String pronunciationUrl;

    @Enumerated(EnumType.STRING)
    private WordProficiencyLevel proficiencyLevel;

    @Enumerated(EnumType.STRING)
    private WordPartOfSpeech partOfSpeech;


    @OneToMany(mappedBy = "word")
    private List<UserWordProgress> userWordProgress;
    @OneToMany(mappedBy = "word")
    private List<StudyHistory> studyHistory;
    //bunlar cascade olmalı mı sonra düşünücem emin değilim şu an unutma yapmayı
    @OneToMany(mappedBy = "word",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<WordMeaning>wordMeanings;
    @OneToMany(mappedBy = "word",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<WordExample> wordExamples;
    @OneToMany(mappedBy = "firstWord",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<WordRelation> firstWordRelations;
    @OneToMany(mappedBy = "secondWord",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<WordRelation> secondWordRelations;


}