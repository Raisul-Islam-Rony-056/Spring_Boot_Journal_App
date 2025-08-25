package com.rony.journalApp.controller;

import com.rony.journalApp.entity.User;
import com.rony.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/create")
    public void createUser(@RequestBody User user){
        userService.createUser(user);
    }

    @GetMapping("/getAll")
    public List<User>getAllUsers(){
        return userService.getAllUser();
    }

    @GetMapping("/{id}")
    public User findUserById(@PathVariable String id){
        return userService.getUserById(id);
    }
    @DeleteMapping("/delete/{userId}")
    public void deleteUser(@PathVariable String userId){
        userService.deleteUser(userId);
    }



}
