package com.aadiverse.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginRequest {

    @NotBlank(message = "Please enter email!")
    @Email(message = "Please enter a valid email!")
    private String email;

    @NotBlank(message = "please enter password")
    @Size(min = 6,message = "Password must be at least 6 characters long")
    private String password;


}
