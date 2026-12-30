package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.SlotbookingRepository;
import com.example.demo.dto.StationDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.VehicleDto;
import com.example.demo.model.Slotbooking;

import feign.FeignException;
@CrossOrigin(origins = "*")
@RequestMapping("/slotbookings")
@RestController
public class SlotbookingController {

	private final SlotbookingRepository slotbookingRepository;
	private final StationClient stationClient;
	private final VehicleClient vehicleClient;
	private final UserClient userClient;
	public SlotbookingController(SlotbookingRepository slotbookingRepository,
			StationClient stationClient, VehicleClient vehicleClient, UserClient userClient) {
		super();
		this.slotbookingRepository = slotbookingRepository;
		this.stationClient = stationClient;
		this.vehicleClient = vehicleClient;
		this.userClient = userClient;
	}
@PostMapping
public ResponseEntity<?> save(@RequestBody Slotbooking slotbooking)
{
	Long station=slotbooking.getStationid();
	try 
	{
		StationDto stationDto=stationClient.findStationBYId(station);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : stationid not found => "+station);
	}
	
	Long user =slotbooking.getUserid();
	try
	{
		UserDto userDto=userClient.findUserById(user);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : userid not found => "+user);
	}

	Long vehicle=slotbooking.getVehicleid();
	try
	{
		VehicleDto vehicleDto=vehicleClient.findvehicleById(vehicle);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : vehicleid not found => "+vehicle);
	}
	slotbooking.setBookingDate(LocalDate.now());
	Slotbooking slotbooking2=slotbookingRepository.save(slotbooking);
return new ResponseEntity<>(slotbooking2,HttpStatus.CREATED);	
}
@GetMapping("/{id}")
public ResponseEntity<?> findSlotbookingByid(@PathVariable("id")Long id)
{
	Slotbooking slotbooking=slotbookingRepository.findById(id).orElse(null);
if(slotbooking==null)
{
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Slotbookingid not found => "+id);
	
}
return ResponseEntity.ok(slotbooking);
}

@GetMapping
public ResponseEntity<List<Slotbooking>> findAll()
{
	List<Slotbooking> list=slotbookingRepository.findAll();
	return ResponseEntity.ok(list);
}


@PutMapping("/{id}")
public ResponseEntity<?> UpdateSlotBooking(@PathVariable("id")Long id,@RequestBody Slotbooking slotbooking)
{
if(slotbookingRepository.existsById(id))
{
	Long station=slotbooking.getStationid();
	try 
	{
		StationDto stationDto=stationClient.findStationBYId(station);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : stationid not found => "+station);
	}
	
	Long user =slotbooking.getUserid();
	try
	{
		UserDto userDto=userClient.findUserById(user);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : userid not found => "+user);
	}

	Long vehicle=slotbooking.getVehicleid();
	try
	{
		VehicleDto vehicleDto=vehicleClient.findvehicleById(vehicle);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : vehicleid not found => "+vehicle);
	}
	slotbooking.setId(id);
	Slotbooking slotbooking2=slotbookingRepository.save(slotbooking);
	return ResponseEntity.ok(slotbooking2);
}
else
{
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Slotbookingid not found => "+id);
}
}

@DeleteMapping("/{id}")
public ResponseEntity<Slotbooking> DeleteSlotBooking(@PathVariable("id")Long id)
{
if(slotbookingRepository.existsById(id))
{
slotbookingRepository.deleteById(id);
return ResponseEntity.noContent().build();
}
return ResponseEntity.notFound().build();
}
}
