package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotbookingDto;
import com.example.demo.dto.vehicleDto;

@FeignClient(name="Vehicle-service")
public interface vehicleClient {
	@GetMapping("/vehicles/{id}")
	public vehicleDto findvehicleById(@PathVariable("id")Long id);
	

}
