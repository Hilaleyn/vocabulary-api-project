package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.UserRequest;
import com.hilaleyn.vocabulary_api.dto.UserResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.entity.enums.UserRole;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequest request){
        //dto > entity
        //içeri giren UserRequest alıp geriye veritabanına kaydedilecek olan Usera döndürmek için
        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPasswordHash(request.getPassword());
        user.setRole(UserRole.USER);// herkes user olsun
       // BeanUtils.copyProperties(request, user); (kaynak, hedef) kolayı varmışş :( ama isimler aynıysa yapıyormuş dikkat
        // MapStruct da kullanılabilir
        return user;
    }

    public UserResponse toDto(User user) {
        // entity > dto
        UserResponse response = new UserResponse();
        response.setEmail(user.getEmail());
        response.setUsername(user.getUsername());
        response.setId(user.getId());
        response.setCreatedAt(user.getCreatedAt());
        response.setDailyGoal(user.getDailyGoal());
        return response;
    }

}
