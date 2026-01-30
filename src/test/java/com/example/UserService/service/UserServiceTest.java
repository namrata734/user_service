package com.example.UserService.service;

import com.example.UserService.Strategy.CoachRoleStrategy;
import com.example.UserService.Strategy.StudentRoleStrategy;
import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.enums.Role;
import com.example.UserService.repository.CoachRepository;
import com.example.UserService.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CoachRepository coachRepository;

    @Mock
    private StudentRoleStrategy studentRoleStrategy;

    @Mock
    private CoachRoleStrategy coachRoleStrategy;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_student_returnResponse() throws Exception{
        UserRequestDto userRequestDto = UserRequestDto.builder()
                .name("a")
                .email("a.gmail.com")
                .role(Role.STUDENT)
                .build();
        UserResponseDto expected = UserResponseDto.builder().role(Role.STUDENT).build();
        when(studentRoleStrategy.createUser(userRequestDto)).thenReturn(expected);
        UserResponseDto actual = userService.createUser(userRequestDto);

        assertEquals(expected, actual);
        verify(studentRoleStrategy).createUser(userRequestDto);
        verify(coachRoleStrategy, never()).createUser(any());
    }
}
