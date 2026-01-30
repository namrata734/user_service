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
import feign.Request;
import feign.RequestTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MemberShipServiceTest {

    @Mock
    private CoachRepository coachRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private InstituteServiceFeignClient client;

    @InjectMocks
    private MemberShipService memberShipService;

    @Test
    void postMembership_student_returnsResponse() throws Exception {
        MembershipRequest request = new MembershipRequest();
        request.setId(1L);
        request.setRole(Role.STUDENT);
        request.setInstituteId(10L);

        when(client.getInstituteById(10L)).thenReturn(InstituteResponse.builder().id(10L).build());

        Student student = new Student();
        student.setId(1L);
        student.setName("Student A");
        student.setEmail("student@example.com");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        MembershipResponse response = memberShipService.postMembership(request);

        assertEquals(Role.STUDENT, response.getRole());
        assertEquals(Status.ACTIVE, response.getStatus());
        assertEquals(10L, response.getInstituteId());
        assertEquals("Student A", response.getName());
        verify(studentRepository).save(student);
    }

    @Test
    void postMembership_coach_returnsResponse() throws Exception {
        MembershipRequest request = new MembershipRequest();
        request.setId(2L);
        request.setRole(Role.COACH);
        request.setInstituteId(20L);

        when(client.getInstituteById(20L)).thenReturn(InstituteResponse.builder().id(20L).build());

        Coach coach = new Coach();
        coach.setId(2L);
        coach.setName("Coach A");
        coach.setEmail("coach@example.com");
        when(coachRepository.findById(2L)).thenReturn(Optional.of(coach));
        when(coachRepository.save(any(Coach.class))).thenAnswer(invocation -> invocation.getArgument(0));

        MembershipResponse response = memberShipService.postMembership(request);

        assertEquals(Role.COACH, response.getRole());
        assertEquals(Status.ACTIVE, response.getStatus());
        assertEquals(20L, response.getInstituteId());
        assertEquals("Coach A", response.getName());
        verify(coachRepository).save(coach);
    }

    @Test
    void postMembership_nullRole_throwsIllegalArgument() {
        MembershipRequest request = new MembershipRequest();
        request.setId(1L);
        request.setRole(null);
        request.setInstituteId(10L);

        when(client.getInstituteById(10L)).thenReturn(InstituteResponse.builder().id(10L).build());

        assertThrows(IllegalArgumentException.class, () -> memberShipService.postMembership(request));
    }

    @Test
    void postMembership_instituteNotFound_throwsRuntime() {
        MembershipRequest request = new MembershipRequest();
        request.setId(1L);
        request.setRole(Role.STUDENT);
        request.setInstituteId(10L);

        Request feignRequest = Request.create(
                Request.HttpMethod.GET,
                "/getInstitute/10",
                Collections.emptyMap(),
                null,
                Charset.defaultCharset(),
                new RequestTemplate()
        );
        when(client.getInstituteById(10L)).thenThrow(
                new feign.FeignException.NotFound("not found", feignRequest, null, null)
        );

        assertThrows(RuntimeException.class, () -> memberShipService.postMembership(request));
    }

    @Test
    void postMembership_studentNotFound_throwsRuntime() {
        MembershipRequest request = new MembershipRequest();
        request.setId(99L);
        request.setRole(Role.STUDENT);
        request.setInstituteId(10L);

        when(client.getInstituteById(10L)).thenReturn(InstituteResponse.builder().id(10L).build());
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> memberShipService.postMembership(request));
    }

    @Test
    void getMembershipById_coach_returnsResponse() throws Exception {
        Coach coach = new Coach();
        coach.setId(3L);
        coach.setName("Coach B");
        coach.setStatus(Status.ACTIVE);
        coach.setInstituteId(30L);
        when(coachRepository.findById(3L)).thenReturn(Optional.of(coach));

        MembershipResponse response = memberShipService.getMembershipById(3L, Role.COACH);

        assertEquals(Role.COACH, response.getRole());
        assertEquals(Status.ACTIVE, response.getStatus());
        assertEquals(30L, response.getInstituteId());
        assertEquals("Coach B", response.getName());
    }

    @Test
    void getMembershipById_student_returnsResponse() throws Exception {
        Student student = new Student();
        student.setId(4L);
        student.setName("Student B");
        student.setStatus(Status.INACTIVE);
        student.setInstituteId(40L);
        when(studentRepository.findById(4L)).thenReturn(Optional.of(student));

        MembershipResponse response = memberShipService.getMembershipById(4L, Role.STUDENT);

        assertEquals(Role.STUDENT, response.getRole());
        assertEquals(Status.INACTIVE, response.getStatus());
        assertEquals(40L, response.getInstituteId());
        assertEquals("Student B", response.getName());
    }

    @Test
    void updateMembershipStatus_student_updatesAndReturnsMessage() {
        Student student = new Student();
        student.setId(5L);
        student.setStatus(Status.INACTIVE);
        when(studentRepository.findById(5L)).thenReturn(Optional.of(student));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        String response = memberShipService.updateMembershipStatus(5L, Role.STUDENT, Status.ACTIVE);

        assertEquals("updated status i.e. ACTIVE having userid : 5", response);
        assertEquals(Status.ACTIVE, student.getStatus());
        verify(studentRepository).save(student);
    }

    @Test
    void updateMembershipStatus_nullInputs_throwNullPointer() {
        assertThrows(NullPointerException.class, () ->
                memberShipService.updateMembershipStatus(null, Role.STUDENT, Status.ACTIVE));
    }
}
