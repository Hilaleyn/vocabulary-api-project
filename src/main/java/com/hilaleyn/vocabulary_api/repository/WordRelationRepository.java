package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.WordRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WordRelationRepository extends JpaRepository <WordRelation ,Integer> {
}
