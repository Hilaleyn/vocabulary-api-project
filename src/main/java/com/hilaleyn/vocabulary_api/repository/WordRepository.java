package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WordRepository extends JpaRepository <Word,Integer>  {
    boolean existsByEnglishWord(String EnglishWord);
}
