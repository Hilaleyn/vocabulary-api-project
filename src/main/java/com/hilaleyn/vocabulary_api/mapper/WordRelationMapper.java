package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.request.WordRelationRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordRelationResponse;
import com.hilaleyn.vocabulary_api.entity.WordRelation;
import org.springframework.stereotype.Component;

@Component
public class WordRelationMapper {

    //dto> entity
    public WordRelation toEntity(WordRelationRequest request) {
        WordRelation wordRelation = new WordRelation();
        wordRelation.setRelationType(request.getRelationType());
        //firstWord için ve secondWord için yapamadım çünkü response kısmında word değişkeniyle request
        //kısmında int değişkeniyle olunca tip uyuşmazlızlığı oldu

        return wordRelation;

    }

    public WordRelationResponse toDto(WordRelation wordRelation) {
        WordRelationResponse response = new WordRelationResponse();
        response.setId(wordRelation.getId());
        response.setRelationType(wordRelation.getRelationType());

        return response;
    }


}
