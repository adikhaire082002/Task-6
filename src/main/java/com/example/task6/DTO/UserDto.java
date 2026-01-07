package com.example.task6.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

@Data
public class UserDto {

    @NotBlank(message = "Name should not be empty or blank or null")
    private String name;
    @Email(message = "enter email in valid format")
    private String email;
    @NotBlank(message = "Address should not be empty or blank or null")
    private String address;
    @NotBlank(message = "Password should not be empty or blank or null")
    private String password;
}
