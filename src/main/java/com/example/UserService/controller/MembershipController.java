package com.example.UserService.controller;

import com.example.UserService.dto.MembershipRequest;
import com.example.UserService.dto.MembershipResponse;
import com.example.UserService.enums.Role;
import com.example.UserService.enums.Status;
import com.example.UserService.service.MemberShipService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/membership")
@Slf4j
public class MembershipController {

    @Autowired
    private MemberShipService memberShipService;

    @PostMapping("/")
    public ResponseEntity<MembershipResponse> postMembershipUser(@RequestBody MembershipRequest membershipRequest) throws Exception {
        log.info("post user membership called having user id :{}", membershipRequest.getId());
        MembershipResponse membershipResponse = memberShipService.postMembership(membershipRequest);
        return ResponseEntity.ok(membershipResponse);
    }

    @GetMapping("/userId/{userId}/role/{role}")
    public ResponseEntity<MembershipResponse> getMembershipByUserId(@PathVariable Long userId, @PathVariable Role role) throws Exception{
        log.info("get User membership called having user id :{}", userId);
        MembershipResponse membershipResponse = memberShipService.getMembershipById(userId, role);
        return ResponseEntity.ok(membershipResponse);
    }

    @PatchMapping("/role/{role}/userId/{userId}/status/{status}")
    public ResponseEntity<String> updateUserMembershipStatus(@PathVariable Role role, @PathVariable Long userId, @PathVariable Status status) throws Exception {
        log.info("updated user membership called having user id: {}", userId);
        String response = memberShipService.updateMembershipStatus( userId, role, status);
        return ResponseEntity.ok(response);
    }
}