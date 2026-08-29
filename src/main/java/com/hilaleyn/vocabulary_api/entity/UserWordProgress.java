package com.hilaleyn.vocabulary_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="user_word_progress",uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "word_id"})
        //Composite Unique Constraint için çok önemli
})
public class UserWordProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private int consecutiveCorrectAnswers;

    @Column
    private LocalDateTime lastStudiedAt;

    @Column
    private LocalDate nextStudyDate;

    private boolean learned=false;// başta bilmiyor çünkü

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;
}
