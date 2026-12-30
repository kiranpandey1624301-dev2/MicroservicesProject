package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.UserDto;

@FeignClient(name="User-service")
public interface UserClient  {
@GetMapping("/users/{id}")
public UserDto findUserById(@PathVariable("id") Long id);

}
