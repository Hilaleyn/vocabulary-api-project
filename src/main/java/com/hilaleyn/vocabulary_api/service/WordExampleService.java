package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.request.WordExampleRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordExampleResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.WordExample;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceNotFoundException;
import com.hilaleyn.vocabulary_api.mapper.WordExampleMapper;
import com.hilaleyn.vocabulary_api.repository.WordExampleRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class WordExampleService {
    private final WordExampleRepository wordExampleRepository;
    private final WordRepository wordRepository;
    private final WordExampleMapper wordExampleMapper;


    public WordExampleResponse saveWordExample(WordExampleRequest request) {

       Word word = wordRepository.findById(request.getWordId()).orElseThrow(()->new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));
        WordExample wordExample = wordExampleMapper.toEntity(request);
        wordExample.setWord(word);
        wordExampleRepository.save(wordExample);

        return wordExampleMapper.toDto(wordExample);
    }


}
