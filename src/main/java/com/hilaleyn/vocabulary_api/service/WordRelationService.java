package com.hilaleyn.vocabulary_api.service;


import com.hilaleyn.vocabulary_api.dto.request.WordRelationRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordRelationResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.WordRelation;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceNotFoundException;
import com.hilaleyn.vocabulary_api.mapper.WordRelationMapper;
import com.hilaleyn.vocabulary_api.repository.WordRelationRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WordRelationService {
    private final WordRelationRepository wordRelationRepository;
    private final WordRepository wordRepository;
    private final WordRelationMapper wordRelationMapper;

   public WordRelationResponse saveWordRelation(WordRelationRequest request) {
       Word firstWord = wordRepository.findById(request.getFirstWordId()).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
       Word secondWord = wordRepository.findById(request.getSecondWordId()).orElseThrow(()-> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
       WordRelation wordRelation = wordRelationMapper.toEntity(request);
       wordRelation.setFirstWord(firstWord);
       wordRelation.setSecondWord(secondWord);
       wordRelationRepository.save(wordRelation);
       return wordRelationMapper.toDto(wordRelation);
   }

}
