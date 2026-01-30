package com.example.UserService.Strategy;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.entity.Coach;
import com.example.UserService.enums.Role;
import com.example.UserService.repository.CoachRepository;
import org.springframework.stereotype.Service;

@Service
public class CoachRoleStrategy implements RoleStrategy {
    private final CoachRepository coachRepository;

    public CoachRoleStrategy(CoachRepository coachRepository) {
        this.coachRepository = coachRepository;
    }

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        Coach coach = Coach.builder()
                .email(userRequestDto.getEmail())
                .name(userRequestDto.getName())
                .build();
        Coach savedCoach = coachRepository.save(coach);
        return UserResponseDto.builder()
                .name(savedCoach.getName())
                .email(savedCoach.getEmail())
                .role(Role.COACH)
                .id(savedCoach.getId())
                .build();
    }
}
