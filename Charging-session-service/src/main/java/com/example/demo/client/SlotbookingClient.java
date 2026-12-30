package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotbookingDto;

@FeignClient(name="Slot-booking-service")
public interface SlotbookingClient {
	@GetMapping("/slotbookings/{id}")
	public SlotbookingDto findSlotbookingByid(@PathVariable("id")Long id);
	

}
