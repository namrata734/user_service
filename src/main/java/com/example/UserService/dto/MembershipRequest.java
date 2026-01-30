package com.example.UserService.dto;

import com.example.UserService.enums.Role;
import lombok.Builder;
import lombok.Data;


@Data
public class MembershipRequest {
    private Long id;
    private Role role;
    private Long instituteId;
}
