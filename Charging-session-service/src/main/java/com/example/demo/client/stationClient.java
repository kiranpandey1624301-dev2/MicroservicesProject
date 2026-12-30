package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotbookingDto;
import com.example.demo.dto.stationDto;

@FeignClient(name="Station-service")
public interface stationClient {
	@GetMapping("/stations/{id}")
	public stationDto findStationBYId(@PathVariable("id")Long id);

	

}
