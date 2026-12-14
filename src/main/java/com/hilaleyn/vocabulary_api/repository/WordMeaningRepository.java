package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.WordMeaning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WordMeaningRepository extends JpaRepository <WordMeaning,Integer> {
    Optional<WordMeaning> findByWordId(Integer wordId);
    @Query(value ="SELECT * FROM word_meanings WHERE word_id != ?1 ORDER BY RANDOM() LIMIT 4", nativeQuery = true)
    List<WordMeaning> findOptions(Integer word_id);//buraya index eklemem lazım sql çalışmam lazım unutmaaa

}
//@Query(value ="SELECT * FROM word_meanings WHERE word_id != ?1 ORDER BY RANDOM() LIMIT 4", nativeQuery = true)
//List<WordMeaning> findOptions(Integer word_id);//buraya index eklemem lazım sql çalışmam lazım unutmaaa

