package com.hilaleyn.vocabulary_api.service;


import com.hilaleyn.vocabulary_api.dto.request.UserRequest;
import com.hilaleyn.vocabulary_api.dto.response.UserResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceAlreadyExistsException;
import com.hilaleyn.vocabulary_api.mapper.UserMapper;
import com.hilaleyn.vocabulary_api.rabbitmq.NotificationPublisher;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final NotificationPublisher notificationPublisher;

    public UserResponse registerUser(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException(MessageType.EMAIL_ALREADY);
        }
        User user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        notificationPublisher.publishNotification(user.getEmail());//swagger üzerinden rabbitmq kontrol etmek için yaptım
        return userMapper.toDto(user);
    }



    @PreAuthorize("#id == authentication.principal.id")
    public void deleteUser(Integer id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()) {
            userRepository.deleteById(id);
        }
    }
}