package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.request.LoginRequest;
import com.hilaleyn.vocabulary_api.security.JwtService;
import com.hilaleyn.vocabulary_api.security.MyUserDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class LoginController {
    private final MyUserDetailsService myUserDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid  @RequestBody LoginRequest loginRequest) {

        try {
            UserDetails userDetails = myUserDetailsService.loadUserByUsername(loginRequest.getEmail());
            //şifre için
            boolean matches = passwordEncoder.matches(loginRequest.getPassword(), userDetails.getPassword());
            //zaten loadUserByUsername ile veritabanındaki şifreye erişmiş olmuştuk
            if(matches) {
                String token = jwtService.generateToken(userDetails);
                Map<String, String> response = new HashMap<>();
                response.put("token", token);

                return ResponseEntity.ok(response);

            }
            else{
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect password");
            }
        }

        catch(UsernameNotFoundException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Registered user not found.");

        }
        catch (Exception exception) {
            exception.printStackTrace();
            return ResponseEntity.badRequest().body("Hata detayı:" + exception.getMessage());
        }
    }
}
