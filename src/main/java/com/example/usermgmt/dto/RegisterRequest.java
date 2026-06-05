package com.example.usermgmt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterRequest {

    private String name;

    @Email
    private String email;

    @Pattern(
            regexp =
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\\\d).{8,}$\" "
            )
    private String password;
}
