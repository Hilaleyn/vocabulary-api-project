package com.hilaleyn.vocabulary_api.repository;

import com.hilaleyn.vocabulary_api.entity.Word;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface WordRepository extends JpaRepository <Word,Integer>  {
    boolean existsByEnglishWord(String EnglishWord);
    @Query(value = "SELECT * FROM words WHERE Id NOT IN  (SELECT word_id FROM user_word_progress WHERE user_id = :userId)LIMIT :newWordCount ",nativeQuery = true)
    List<Word> findWordsByUserId(int userId, int newWordCount);//LIMIT:newWordCount böyle yazılmaması gerekiyormuş hatayı buradan alıyormuşum ????

}
