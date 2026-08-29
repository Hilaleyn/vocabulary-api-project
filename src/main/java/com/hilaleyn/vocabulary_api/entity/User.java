package com.hilaleyn.vocabulary_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hilaleyn.vocabulary_api.entity.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;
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
    private UserRole role;

    @Column()
    private int dailyGoal=20;
    // ileride bu kısmı kullanıcıya seçtirebilirim ama İLERİDEEE

    @CreationTimestamp
    @Column(name="created_at", nullable = true)
    private LocalDateTime createdAt;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<UserWordProgress> userWordProgress;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<StudyHistory> studyHistory;
}