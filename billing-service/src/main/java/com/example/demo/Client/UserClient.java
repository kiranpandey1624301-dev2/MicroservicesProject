package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.userDto;


@FeignClient(name="User-service")
public interface UserClient {
@GetMapping("/users/{id}")
public userDto findUserById(@PathVariable("id") Long id);
}
