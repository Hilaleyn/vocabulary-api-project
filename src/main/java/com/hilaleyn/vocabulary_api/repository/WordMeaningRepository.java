package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.WordMeaning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WordMeaningRepository extends JpaRepository <WordMeaning,Integer> {

}
