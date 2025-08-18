package com.systemltd.controller;

import com.systemltd.dto.user.UserDto;
import com.systemltd.entities.User;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import com.systemltd.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    // Insert new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }


    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Long id)
    {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody User updateUser){
       return userService.updateUser(id,updateUser);
    }

    @GetMapping("/subject/{id}")
    public List<UserDto> findUserOfSubject(@PathVariable Long id){
        return userService.findUserOfSubject(id);
    }

    @GetMapping("/role/{role}")
    public List<User> findUsersByRole(@PathVariable String role){
        userService.findUsersByEmailDomain("@systemsltd.com").forEach(user->{
            System.out.println(user.getEmail());
        });
        return  userService.findUsersByRole(role);
    }
}