package com.hilaleyn.vocabulary_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import jakarta.persistence.*;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="study_history")
public class StudyHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String sessionId;

    @Column
    private boolean isCorrect;

    @Column
    private int timeSpentSeconds;

    @Column
    private LocalDateTime answeredAt;

    @Column
    private String givenAnswer;

    @Enumerated(EnumType.STRING)
    private StudyMode studyMode;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "word_id")
    @JsonIgnore
    private Word word;

}
