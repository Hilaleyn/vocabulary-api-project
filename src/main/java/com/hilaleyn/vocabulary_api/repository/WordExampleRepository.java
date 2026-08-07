package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.WordExample;
import com.hilaleyn.vocabulary_api.entity.enums.ExampleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WordExampleRepository extends JpaRepository <WordExample,Integer > {
    Optional<WordExample> findByExampleTypeAndWordId(ExampleType exampleType, Integer wordId);
}
