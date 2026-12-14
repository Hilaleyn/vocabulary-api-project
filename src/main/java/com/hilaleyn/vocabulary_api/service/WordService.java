package com.hilaleyn.vocabulary_api.service;
import com.hilaleyn.vocabulary_api.dto.request.WordRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceAlreadyExistsException;
import com.hilaleyn.vocabulary_api.mapper.WordMapper;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;


@RequiredArgsConstructor
@Service
public class WordService {
    private final WordRepository wordRepository;
    private final WordMapper wordMapper;

    public WordResponse saveWord(WordRequest request) {

        String editedWord = request.getEnglishWord().toLowerCase(Locale.ROOT).trim();
        request.setEnglishWord(editedWord);

        //aynı kelimeden var mı??
        if(wordRepository.existsByEnglishWord(request.getEnglishWord())){
            throw new ResourceAlreadyExistsException(MessageType.WORD_ALREADY);
        }

        Word word = wordMapper.toEntity(request);
        wordRepository.save(word);
        return wordMapper.toDto(word);
    }

}
