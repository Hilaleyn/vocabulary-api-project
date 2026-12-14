package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.response.QuestionResponse;
import com.hilaleyn.vocabulary_api.dto.request.StudyHistoryRequest;
import com.hilaleyn.vocabulary_api.dto.response.StudyHistoryResponse;
import com.hilaleyn.vocabulary_api.dto.request.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.entity.*;
import com.hilaleyn.vocabulary_api.entity.enums.ExampleType;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceNotFoundException;
import com.hilaleyn.vocabulary_api.mapper.StudyHistoryMapper;
import com.hilaleyn.vocabulary_api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@RequiredArgsConstructor
@Service
public class StudyHistoryService {
    private final StudyHistoryRepository studyHistoryRepository;
    private final StudyHistoryMapper studyHistoryMapper;
    private final WordRepository wordRepository;
    private final UserRepository userRepository;
    private final WordExampleRepository wordExampleRepository;
    private final WordMeaningRepository wordMeaningRepository;
    private final UserWordProgressService userWordProgressService;

    public QuestionResponse question(int wordId, StudyMode studyMode) {


        if(studyMode== StudyMode.FILL_IN_THE_BLANK) {;

            WordExample wordExample = wordExampleRepository.findByExampleTypeAndWordId(ExampleType.QUIZ_SENTENCE, wordId).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
            String sentence = wordExample.getExampleSentence();
            String sentenceQuestion = sentence.replace("{{"+wordExample.getWord().getEnglishWord() +"}}", "_____");

            QuestionResponse response = new QuestionResponse();


            response.setWordId(wordId);
            response.setStudyMode(studyMode);
            response.setQuestionText(sentenceQuestion);

            return response;

        }
        else if (studyMode == StudyMode.TEST) {

            WordMeaning wordMeaning = wordMeaningRepository.findByWordId(wordId).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));

            String correctAnswer = wordMeaning.getTurkishMeaning();
            // şıklar biri doğru türkçe anlam diğer 4 tane rastgele türkçe anlam
            List<String> options = new ArrayList<>();
            options.add(correctAnswer);
            List<WordMeaning> wrongAnswer= wordMeaningRepository.findOptions(wordId);

            for (int i =0; i<4; i++) {
                options.add(wrongAnswer.get(i).getTurkishMeaning());
            }
            Collections.shuffle(options); // sonra bütün şıklar karışsın ki hep aynı şıkda olmasın doğru olan cevap
            QuestionResponse response = new QuestionResponse();
            response.setOption(options);
            response.setWordId(wordId);
            response.setStudyMode(studyMode);
            response.setQuestionText(wordMeaning.getWord().getEnglishWord());

            return response;
        }

        return new QuestionResponse();
    }

    @Transactional
    public StudyHistoryResponse saveStudyHistory(StudyHistoryRequest request) {
        Word word = wordRepository.findById(request.getWordId()).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
        User user = userRepository.findById(request.getUserId()).orElseThrow(()-> new ResourceNotFoundException(MessageType.USER_NOT_FOUND));

        String studyGivenAnswer = request.getGivenAnswer();
        StudyHistory studyHistory = studyHistoryMapper.toEntity(request);
        studyHistory.setAnsweredAt(LocalDateTime.now());
        studyHistory.setWord(word);
        studyHistory.setUser(user);



        boolean answerCorrect= false;

        if (request.getStudyMode()==StudyMode.FILL_IN_THE_BLANK) {
            if(studyGivenAnswer.equals(word.getEnglishWord().toLowerCase(Locale.ROOT).trim())) {
                answerCorrect=true;

            }
            else {
                studyHistory.setCorrect(false);

            }
        }
        else if (request.getStudyMode()==StudyMode.TEST) {
            WordMeaning wordMeaning = wordMeaningRepository.findByWordId(word.getId()).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
            if(studyGivenAnswer.equals(wordMeaning.getTurkishMeaning())) {
                answerCorrect=true;

            }

        }
        studyHistory.setCorrect(answerCorrect);
        studyHistoryRepository.save(studyHistory);

        UserWordProgressRequest progressRequest = new UserWordProgressRequest();
        progressRequest.setUserId(user.getId());
        progressRequest.setWordId(word.getId());
        progressRequest.setCorrect(answerCorrect);
        userWordProgressService.saveWordProgress(progressRequest);


        return studyHistoryMapper.toDto(studyHistory);
    }

}

