package com.example.task6.DTO;

import com.example.task6.CustomValidators.ValidPhoneNo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

@Data
public class UserDto {

    @NotBlank(message = "Name should not be empty or blank or null")
    private String name;

    @Email(message = "enter email in valid format")
    @NotBlank(message = "Email should not be blank")
    private String email;

    @NotBlank(message = "Address should not be empty or blank or null")
    private String address;

    @NotBlank(message = "Password should not be empty or blank or null")
    private String password;

    @NotBlank(message = "Phone number should not be blank or empty")
    @ValidPhoneNo
    private String phone;

    @Min(value = 18,message = "You cant create account , age should be greater than 18")
    private int age;
}
