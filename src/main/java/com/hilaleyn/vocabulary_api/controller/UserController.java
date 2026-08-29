package com.hilaleyn.vocabulary_api.controller;


import com.hilaleyn.vocabulary_api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@Valid  @PathVariable int id){
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // geriye veri veya body vermeyecek ya hani yani sadece arka planda olacak bitecek o kadar
   }
}
