package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.StudyHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudyHistoryRepository extends JpaRepository <StudyHistory,Integer>  {

}
