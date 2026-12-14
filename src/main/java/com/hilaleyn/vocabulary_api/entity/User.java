package com.hilaleyn.vocabulary_api.entity;

import com.hilaleyn.vocabulary_api.entity.enums.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false,length = 20) // unique olmasına gerek yok id leri farklı sonuçta
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 255 )
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private UserRole role=UserRole.USER;

    @Column()
    private int dailyGoal=20;

    @CreationTimestamp
    @Column(name="created_at", nullable = true)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<UserWordProgress> userWordProgress;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<StudyHistory> studyHistory;
}