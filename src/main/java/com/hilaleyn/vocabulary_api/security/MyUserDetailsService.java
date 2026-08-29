package com.hilaleyn.vocabulary_api.security;

import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository=userRepository;

    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       User user= userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("No user"));
        // bu kendiliğinden tanımlı security ile beraber geliyor yani hani yani metotun içinde username yazmasına bakma
       MyUserDetails myUserDetails = new MyUserDetails(user);
       return myUserDetails;
    }
}
