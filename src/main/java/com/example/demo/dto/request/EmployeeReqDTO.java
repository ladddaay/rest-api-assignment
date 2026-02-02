package com.example.demo.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class EmployeeReqDTO {
    @NotBlank(message = "name must not be blank")
    private String name;

    @NotBlank(message = "email must not be black")
    @Email(message = "invalid email format")
    private String email;

    private boolean isActive;

    @NotBlank(message = "password must not be blank")
    @Size(min = 3, message = "password length must be grater than 3")
    private String password;
}