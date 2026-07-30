package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.UserRequest;
import com.hilaleyn.vocabulary_api.dto.UserResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.mapper.UserMapper;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    // hesaba kayıt olmak için
    public UserResponse registerUser(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("This email address is already in use.");
        }
        User user = userMapper.toEntity(request);
        userRepository.save(user);
        return userMapper.toDto(user);
        //başka bir sınıftan çağırdık ya metodu yani metot aynı sınıfın içinde değil ya neden class. yı unutuyorsun?
    }


}
