package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.WordExample;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WordExampleRepository extends JpaRepository <WordExample,Integer > {
}
