package com.example.UserService.dto;

import com.example.UserService.enums.Role;
import com.example.UserService.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MembershipResponse {
    private Long id;
    private Long instituteId;
    private Status status;
    private Role role;
    private String name;
}
