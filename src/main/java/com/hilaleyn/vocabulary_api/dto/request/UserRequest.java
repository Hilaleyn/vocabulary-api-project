package com.hilaleyn.vocabulary_api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserRequest {
    //kullanıcının girdiği değerler

    @NotBlank
    @Size(min=3, max=25)
    private String username;

    @NotBlank
    @Email(message="Enter a valid email.")
    private String email;

    @NotBlank
    @Size(min=6, max=12, message = "Password must be 6–12 characters long.")
    private String password;

}
