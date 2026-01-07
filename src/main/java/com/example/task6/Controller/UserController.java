package com.example.task6.Controller;

import com.example.task6.DTO.UserDto;
import com.example.task6.Entity.User;
import com.example.task6.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  //Combination of @Controller and @ResponseBody
@RequestMapping("user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid UserDto user){
        String add = userService.add(user);
        return  new ResponseEntity<>(add,HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody @Valid UserDto user,@RequestParam int userId){
        String update = userService.update(user,userId);
        return  new ResponseEntity<>(update,HttpStatus.OK);

    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser(@RequestParam int userId){
        String delete = userService.delete(userId);
        return  new ResponseEntity<>(delete,HttpStatus.GONE);
    }

    @GetMapping("/getUser")
    public ResponseEntity<?> getUser(@RequestParam int id){
        User user = userService.get(id);
        return  new ResponseEntity<>(user, HttpStatus.FOUND);
    }

    @GetMapping("/allUsers")
    public ResponseEntity<?> getAllUsers(){
        List<User> users = userService.findAll();
        return  new ResponseEntity<>(users, HttpStatus.OK);
    }

}
