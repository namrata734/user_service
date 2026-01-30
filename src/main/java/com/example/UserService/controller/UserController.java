package com.example.UserService.controller;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.enums.Role;
import com.example.UserService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("")
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto userRequestDto) throws Exception {
        UserResponseDto response = userService.createUser(userRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/id/{id}/role/{role}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id, @PathVariable Role role) {
        UserResponseDto response = userService.getUserById(id, role);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/id/{id}")
    public ResponseEntity<String> updateUserByEmail(@PathVariable Long id, @RequestBody UserResponseDto userResponseDto) {
        String response = userService.updateUserByEmail(id, userResponseDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/id/{id}/role/{role}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id, @PathVariable Role role) {
        String response = userService.deleteUserById(id, role);
        return ResponseEntity.ok(response);
    }
}
