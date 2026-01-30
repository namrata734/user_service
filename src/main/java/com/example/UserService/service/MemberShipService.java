package com.example.UserService.service;

import com.example.UserService.client.InstituteServiceFeignClient;
import com.example.UserService.dto.InstituteResponse;
import com.example.UserService.dto.MembershipRequest;
import com.example.UserService.dto.MembershipResponse;
import com.example.UserService.entity.Coach;
import com.example.UserService.entity.Student;
import com.example.UserService.enums.Role;
import com.example.UserService.enums.Status;
import com.example.UserService.repository.CoachRepository;
import com.example.UserService.repository.StudentRepository;
import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MemberShipService {

    @Autowired
    private CoachRepository coachRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private InstituteServiceFeignClient client;

    public MembershipResponse postMembership(MembershipRequest membershipRequest) throws Exception {
        try {
            log.info("calling external institute service having id:{}", membershipRequest.getInstituteId());
            InstituteResponse instituteResponse = client.getInstituteById(membershipRequest.getInstituteId());
            log.info("institute response is fetched from institute service having id:{}", membershipRequest.getInstituteId());
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Institute not found");
        }
        if(membershipRequest.getRole() == null) {
            throw new IllegalArgumentException("role cannot be null");
        }
        if(Role.STUDENT.equals(membershipRequest.getRole())){
            log.info("Updating and Saving the data into Student repository");
            Student student = studentRepository.findById(membershipRequest.getId()).orElseThrow(()-> new RuntimeException("Id not found"));
            student.setStatus(Status.ACTIVE);
            student.setInstituteId(membershipRequest.getInstituteId());
            Student savedStudent =  studentRepository.save(student);
            return MembershipResponse.builder()
                    .id(savedStudent.getId())
                    .role(Role.STUDENT)
                    .name(savedStudent.getName())
                    .instituteId(savedStudent.getInstituteId())
                    .status(savedStudent.getStatus())
                    .build();
        }else if(Role.COACH.equals(membershipRequest.getRole())){
            log.info("Updating and Saving the data into Coach repository");
            Coach coach = coachRepository.findById(membershipRequest.getId()).orElseThrow(() -> new RuntimeException("Id not found"));
            coach.setStatus(Status.ACTIVE);
            coach.setInstituteId(membershipRequest.getInstituteId());
            Coach savedCoach =  coachRepository.save(coach);
            return MembershipResponse.builder()
                    .id(savedCoach.getId())
                    .role(Role.COACH)
                    .name(savedCoach.getName())
                    .instituteId(savedCoach.getInstituteId())
                    .status(savedCoach.getStatus())
                    .build();
        }else{
            throw new IllegalArgumentException("Role not found");
        }
    }

    public MembershipResponse getMembershipById(Long userId, Role role) throws Exception {
        log.info("Getting the user membership in membership service by id :{}", userId);
        if(role.equals(Role.COACH)){
            log.info("Getting the coach membership");
            Coach coach = coachRepository.findById(userId).orElseThrow(()-> new RuntimeException("user id not found"));

            return MembershipResponse.builder()
                    .instituteId(coach.getInstituteId())
                    .name(coach.getName())
                    .status(coach.getStatus())
                    .role(Role.COACH)
                    .id(coach.getId())
                    .build();
        }else if(role.equals(Role.STUDENT)){
            log.info("Getting the Student membership");
            Student student = studentRepository.findById(userId).orElseThrow(()-> new RuntimeException("user id not found"));
            return MembershipResponse.builder()
                    .instituteId(student.getInstituteId())
                    .name(student.getName())
                    .status(student.getStatus())
                    .role(Role.STUDENT)
                    .id(student.getId())
                    .build();
        }else{
            throw  new RuntimeException("role not found");
        }
    }

    public String updateMembershipStatus(Long userId, Role role, Status status){
        log.info("membership service called having id :{}", userId);
        if(role == null || userId == null || status == null) throw new NullPointerException("role, userid and status cannot be null");
        if(role.equals(Role.STUDENT)){
             log.info("membership updation for student");
             Student student = studentRepository.findById(userId).orElseThrow(()-> new RuntimeException("user id not found"));
             student.setStatus(status);
             studentRepository.save(student);
        }else if(role.equals(Role.COACH)){
            log.info("membership updation for coach");
            Coach coach = coachRepository.findById(userId).orElseThrow(()-> new RuntimeException("userid not found"));
            coach.setStatus(status);
            coachRepository.save(coach);
        }else{
            throw new IllegalArgumentException("role not found");
        }
        return "updated status i.e. "+status +" having userid : " +userId;
    }

}
