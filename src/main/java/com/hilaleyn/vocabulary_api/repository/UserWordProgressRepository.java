package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserWordProgressRepository extends JpaRepository <UserWordProgress,Integer>  {


    public List <UserWordProgress> findByUserIdAndConsecutiveCorrectAnswers(int userId, int consecutiveCorrectAnswers);
    Optional<UserWordProgress> findByUserIdAndWordId(int userId, int wordId);
    List<UserWordProgress> findByUserId(int userId);
}
