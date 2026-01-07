package com.example.task6.Service;

import com.example.task6.DTO.UserDto;
import com.example.task6.Entity.User;
import com.example.task6.Mapper.UserMapper;
import com.example.task6.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    UserMapper userMapper;

    @Override
    public String add(UserDto userDto) {
            try{
                User user = userMapper.dtoToUser(userDto);
                userRepo.save(user);
                return "User Added Successfully";

            } catch (RuntimeException e) {
                return e.getMessage() +"\n User not added";
            }

    }

    @Override
    public User get(int id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return user;
    }

    @Override
    public  String delete(int id) {
        try{
            User user = userRepo.findById(id).get();
            userRepo.delete(user);
            return "User Deleted Successfully";
        }catch (RuntimeException e) {
            return e.getMessage() +"\n User not deleted";
        }

    }

    @Override
    public String update(UserDto userDto,int id) {
        try{
            User user = userRepo.findById(id).get();
            User user1 = userMapper.dtoToUser(user, userDto);
            userRepo.save(user1);
            return   "User Updated Successfully";
        }catch (RuntimeException e) {
            return e.getMessage() +"\n User not updated";
        }

    }

    @Override
    public List<User> findAll() {
        List<User> all = userRepo.findAll();
        return all;
    }
}
