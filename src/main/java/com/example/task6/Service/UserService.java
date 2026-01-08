package com.example.task6.Service;

import com.example.task6.DTO.UserDto;
import com.example.task6.Entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    public String add(UserDto user);
    public User get(int id);
    public String delete(int id);
    public String update(UserDto user,int userId);
    public List<User> findAll();
}
