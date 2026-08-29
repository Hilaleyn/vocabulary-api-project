package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserWordProgressRepository extends JpaRepository <UserWordProgress,Integer>  {


    Optional<UserWordProgress> findByUserIdAndWordId(int userId, int wordId);
    List<UserWordProgress> findByUserId(int userId);
    List<UserWordProgress> findByUserIdAndLearned(int userId, boolean learned);

    @Query("SELECT uwp FROM UserWordProgress uwp LEFT JOIN FETCH uwp.word  WHERE uwp.user.id = :userId AND uwp.learned = false AND uwp.nextStudyDate <= :date")
    List<UserWordProgress> findIncorrectWithJoinLeft(int userId ,LocalDate date );
}
