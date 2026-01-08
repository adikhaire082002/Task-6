package com.example.task6.Mapper;

import com.example.task6.DTO.UserDto;
import com.example.task6.Entity.User;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User dtoToUser(UserDto dto){
        User user = new User();
                user.setName(dto.getName());
                user.setPassword(dto.getPassword());
                user.setEmail(dto.getEmail());
                user.setAddress(dto.getAddress());
                user.setPhone(dto.getPhone());
                user.setAge(dto.getAge());
                return user;
    }

    public User dtoToUser(User user,UserDto dto){
        user.setName(dto.getName());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setAddress(dto.getAddress());
        user.setPhone(dto.getPhone());
        user.setAge(dto.getAge());
        return user;
    }
}
