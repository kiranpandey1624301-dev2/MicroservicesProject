package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.chargingsessionDto;

@FeignClient(name="Charging-session-service")
public interface ChargingsessionClient {
@GetMapping("/chargingsessions/{id}")
public chargingsessionDto findChargingsessionByid(@PathVariable("id")Long id);
}
