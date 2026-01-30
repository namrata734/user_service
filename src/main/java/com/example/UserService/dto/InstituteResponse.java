package com.example.UserService.dto;

import lombok.Builder;
import lombok.Data;

@Builder
public record InstituteResponse(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        String status,
        String createdAt,
        String updatedAt,
        String adminUserId,
        String adminName,
        String adminEmail,
        String adminPhone
) {
}
