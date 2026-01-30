package com.example.UserService.Strategy;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;
public interface RoleStrategy {
    UserResponseDto createUser(UserRequestDto userRequestDto);

}
