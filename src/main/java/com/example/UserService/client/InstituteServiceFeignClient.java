package com.example.UserService.client;

import com.example.UserService.dto.InstituteResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "institute-service-client",
        url = "${institute.service.base-url}"
)
public interface InstituteServiceFeignClient {
    @GetMapping("/getInstitute/{id}")
    InstituteResponse getInstituteById(@PathVariable  Long id);
}
