package com.example.UserService.Strategy;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.entity.Student;
import com.example.UserService.enums.Role;
import com.example.UserService.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentRoleStrategy implements RoleStrategy {
    private final StudentRepository studentRepository;

    public StudentRoleStrategy(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        Student student = Student.builder()
                .name(userRequestDto.getName())
                .email(userRequestDto.getEmail())
                .build();
        Student savedStudent = studentRepository.save(student);
        return UserResponseDto.builder()
                .id(savedStudent.getId())
                .name(savedStudent.getName())
                .email(savedStudent.getEmail())
                .role(Role.STUDENT)
                .build();
    }
}
