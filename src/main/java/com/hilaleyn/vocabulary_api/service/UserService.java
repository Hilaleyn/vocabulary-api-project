package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.UserRequest;
import com.hilaleyn.vocabulary_api.dto.UserResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceAlreadyExistsException;
import com.hilaleyn.vocabulary_api.mapper.UserMapper;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // hesaba kayıt olmak için
    public UserResponse registerUser(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException(MessageType.EMAIL_ALREADY);
        }
        User user = userMapper.toEntity(request);
        userRepository.save(user);
        return userMapper.toDto(user);
    }
    //hesaba giriş yapmak için



    // kullanıcı hesabını silmek istediği zaman
    public void deleteUser(Integer id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()) {
            userRepository.deleteById(id); //id deyip içine nesne get edemem
        }//başka biri diğerinin hesabını silemez bu olayı security çalışınca halledicem.
    }

}
