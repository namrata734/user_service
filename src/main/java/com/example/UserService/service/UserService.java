package com.example.UserService.service;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.Strategy.CoachRoleStrategy;
import com.example.UserService.Strategy.StudentRoleStrategy;
import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.entity.Coach;
import com.example.UserService.entity.Student;
import com.example.UserService.enums.Role;
import com.example.UserService.repository.CoachRepository;
import com.example.UserService.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final CoachRepository coachRepository;
    private final StudentRepository studentRepository;
    private final StudentRoleStrategy studentRoleStrategy;
    private final CoachRoleStrategy coachRoleStrategy;

    public UserService(
            CoachRepository coachRepository,
            StudentRepository studentRepository,
            StudentRoleStrategy studentRoleStrategy,
            CoachRoleStrategy coachRoleStrategy
    ) {
        this.coachRepository = coachRepository;
        this.studentRepository = studentRepository;
        this.studentRoleStrategy = studentRoleStrategy;
        this.coachRoleStrategy = coachRoleStrategy;
    }

    public UserResponseDto createUser(UserRequestDto userRequestDto) throws Exception{
        if(userRequestDto.getRole() == null){
            throw new IllegalStateException("Role cannot be null");
        }
        Role role = userRequestDto.getRole();
        if (role == Role.STUDENT) {
            return studentRoleStrategy.createUser(userRequestDto);
        }
        if (role == Role.COACH) {
            return coachRoleStrategy.createUser(userRequestDto);
        }
        throw new IllegalArgumentException("Invalid Role: " + role);
    }

    public UserResponseDto getUserById(Long id, Role role){
        if( role ==  null ){
            throw new IllegalStateException("Role cannot be null");
        }
        if(role.equals(Role.COACH)){
            Coach coach = coachRepository.findById(id).orElseThrow(() -> new IllegalStateException("coach id not found"));
            return UserResponseDto.builder()
                    .id(coach.getId())
                    .name(coach.getName())
                    .email(coach.getEmail())
                    .role(Role.COACH)
                    .build();
        }else if(role.equals(Role.STUDENT)){
            Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalStateException("student id not found"));
            return UserResponseDto.builder()
                    .id(student.getId())
                    .name(student.getName())
                    .email(student.getEmail())
                    .role(Role.STUDENT)
                    .build();
        }else{
            throw new IllegalArgumentException("Invalid Role: " + role);
        }
    }

    public String updateUserByEmail(Long id, UserResponseDto userResponseDto){
        Role role = userResponseDto.getRole();
        if(role == null){
            throw new IllegalArgumentException("Role cannot be null");
        }
        if(role.equals(Role.COACH)){
            Coach coach = coachRepository.findById(id).orElseThrow(()-> new IllegalStateException("coach id not found"));
            coach.setName(userResponseDto.getName());
            coach.setEmail(userResponseDto.getEmail());
            Coach updatedCoach = coachRepository.save(coach);
            return "Coach updated with id: " + updatedCoach.getId();
        }else if(role.equals(Role.STUDENT)){
            Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalStateException("student id not found"));
            student.setName(userResponseDto.getName());
            student.setEmail(userResponseDto.getEmail());
            Student updatedStudent = studentRepository.save(student);
            return "Student updated with id: " + updatedStudent.getId();
        }else {
            throw new IllegalArgumentException("Invalid Role: " + role);
        }
    }

    public String deleteUserById(Long id, Role role){
        if(role == null){
            throw new IllegalArgumentException("Role cannot be null");
        }
        if(role.equals(Role.COACH)){
            coachRepository.deleteById(id);
            return "Coach deleted with id: " + id;
        }else if(role.equals(Role.STUDENT)){
            studentRepository.deleteById(id);
            return "Student deleted with id: " + id;
        }else {
            throw new IllegalArgumentException("Invalid Role: " + role);
        }
    }
}
