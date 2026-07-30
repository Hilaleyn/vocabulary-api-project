package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserWordProgressRepository extends JpaRepository <UserWordProgress,Integer>  {
    // n+1 problemini unutma hilall
}
