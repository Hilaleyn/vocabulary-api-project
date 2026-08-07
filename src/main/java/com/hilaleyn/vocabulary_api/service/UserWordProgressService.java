package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.SpacedRepetitionResponse;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceNotFoundException;
import com.hilaleyn.vocabulary_api.mapper.UserWordProgressMapper;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import com.hilaleyn.vocabulary_api.repository.UserWordProgressRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserWordProgressService {
    private final UserWordProgressRepository userWordProgressRepository;
    private final UserWordProgressMapper userWordProgressMapper;
    private final UserRepository userRepository;
    private final WordRepository wordRepository;


    private final int MAX_LIMIT= 50;

    public SpacedRepetitionResponse spacedRepetition(int dailyGoal, int userId ) {

        //hatalı kelimeler + yeni kelime < 50 olmalı eğer olmazsa yeni kelime verilmeyecek geçmiş kelimeler verilecek sadece
        User user = userRepository.findById(userId).orElseThrow();
        int dailyGoals = user.getDailyGoal();


        List<UserWordProgress> incorrectWords = userWordProgressRepository.findByUserIdAndConsecutiveCorrectAnswers(userId, 0);

        int repetitionCount = incorrectWords.size();
        int newWordCount;
        if(repetitionCount >= MAX_LIMIT) {
            newWordCount = 0;
        }
        else {
            if((MAX_LIMIT-repetitionCount)> dailyGoals) {
                newWordCount=dailyGoals;
            }
            else  {
                newWordCount = MAX_LIMIT-repetitionCount;

            }
        }

        List<Word> combinationWord = new ArrayList<>();

        if(newWordCount>0 ) {
           List<Word> newWords = wordRepository.findWordsByUserId(userId, newWordCount);
            combinationWord.addAll(newWords);
        }

        for(int i=0; i<incorrectWords.size(); i++) {
            Word cleaning = incorrectWords.get(i).getWord();//join fetch n+1 problemi var
            combinationWord.add(cleaning);
        }


        SpacedRepetitionResponse response=new SpacedRepetitionResponse();
        response.setDailyGoal(dailyGoal);
        response.setWords(combinationWord);
        return response;
    }

    public UserWordProgressResponse saveWordProgress(UserWordProgressRequest request) {

        Word word = wordRepository.findById(request.getWordId()).orElseThrow(() -> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new ResourceNotFoundException(MessageType.USER_NOT_FOUND));

        Optional<UserWordProgress> progress =  userWordProgressRepository.findByUserIdAndWordId(user.getId(), word.getId());
       UserWordProgress userWordProgress = new UserWordProgress();

       int consecutiveCorrectAnswers = userWordProgress.getConsecutiveCorrectAnswers();
        LocalDate now =LocalDate.now();

        boolean isCorrect = request.isCorrect();
        if(consecutiveCorrectAnswers==0) {
            if (isCorrect) {
                consecutiveCorrectAnswers = 1;
                userWordProgress.setNextStudyDate(now.plusDays(2));
                //tarih 2 gün sonraya ertelenecek ama boşluk doldurma olarak
            }
            else {
                consecutiveCorrectAnswers =0;
                //tarih yarına ertelenecek kartı görme olarak
                userWordProgress.setNextStudyDate(now.plusDays(1));
            }
        }
        else if (consecutiveCorrectAnswers==1) {
            //boşluk doldurma aşamasında
            if (isCorrect) {
                consecutiveCorrectAnswers = 2;
                // tarih 14gün sonraya ertelenecek
                userWordProgress.setNextStudyDate(now.plusDays(14));
            }
            else {
                consecutiveCorrectAnswers = 0;
                //tarih bir gün sonraya ertelenecek
                userWordProgress.setNextStudyDate(now.plusDays(1));
            }

        }

        userWordProgress.setConsecutiveCorrectAnswers(consecutiveCorrectAnswers);
        userWordProgress.setWord(word);
        userWordProgress.setUser(user);

        userWordProgressRepository.save(userWordProgress);
        return userWordProgressMapper.toDto(userWordProgress);
    }
}
