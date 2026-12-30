package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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

import com.example.demo.client.SlotbookingClient;
import com.example.demo.client.stationClient;
import com.example.demo.client.vehicleClient;
import com.example.demo.dao.ChargingsessionRepository;
import com.example.demo.dto.SlotbookingDto;
import com.example.demo.dto.stationDto;
import com.example.demo.dto.vehicleDto;
import com.example.demo.model.Chargingsession;

import feign.FeignException;
import jakarta.ws.rs.Path;
@CrossOrigin(origins = "*")
@RequestMapping("/chargingsessions")
@RestController
public class ChargingsessionController {

	private final ChargingsessionRepository  chargingsessionRepository;
	private final SlotbookingClient slotbookingClient;
	private final vehicleClient vehicleClient;
	private final stationClient stationClient;
	public ChargingsessionController(ChargingsessionRepository chargingsessionRepository,
			SlotbookingClient slotbookingClient, vehicleClient vehicleClient,
			stationClient stationClient) {
		super();
		this.chargingsessionRepository = chargingsessionRepository;
		this.slotbookingClient = slotbookingClient;
		this.vehicleClient = vehicleClient;
		this.stationClient = stationClient;
	}
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody Chargingsession chargingsession)
	{
		Long station=chargingsession.getStationid();
		try {
			stationDto stationDto=stationClient.findStationBYId(station);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Stationid Not Found => "+station);
		}
		
		Long vehicle=chargingsession.getVehicleid();
		try 
		{
			vehicleDto vehicleDto=vehicleClient.findvehicleById(vehicle);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Vehicleid Not Found => "+vehicle);
		}
		
		Long slotbooking=chargingsession.getBookingid();
		try
		{
			SlotbookingDto slotbookingDto=slotbookingClient.findSlotbookingByid(slotbooking);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : bookingid Not Found => "+slotbooking);
		}
		Chargingsession chargingsession2=chargingsessionRepository.save(chargingsession);
		return new ResponseEntity<>(chargingsession2,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> findChargingsessionByid(@PathVariable("id")Long id)
	{
		Chargingsession chargingsession=chargingsessionRepository.findById(id).orElse(null);
		if(chargingsession==null)
		{
		return 	ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : ChargingSessionid Not Found => "+id);
		}
		return ResponseEntity.ok(chargingsession);
}

@GetMapping
public ResponseEntity<List<Chargingsession>> findAll()
{
List<Chargingsession> list=chargingsessionRepository.findAll();
return ResponseEntity.ok(list);
}
@PutMapping("/{id}")
public ResponseEntity<?> UpdateChargingSession(@RequestBody Chargingsession chargingsession ,@PathVariable("id")Long id)
{
if(chargingsessionRepository.existsById(id))
{
	
	Long station=chargingsession.getStationid();
	try {
		stationDto stationDto=stationClient.findStationBYId(station);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Stationid Not Found => "+station);
	}
	
	Long vehicle=chargingsession.getVehicleid();
	try 
	{
		vehicleDto vehicleDto=vehicleClient.findvehicleById(vehicle);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Vehicleid Not Found => "+vehicle);
	}
	
	Long slotbooking=chargingsession.getBookingid();
	try
	{
		SlotbookingDto slotbookingDto=slotbookingClient.findSlotbookingByid(slotbooking);
	}
	catch(FeignException.NotFound e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : bookingid Not Found => "+slotbooking);
	}
			chargingsession.setId(id);
			Chargingsession chargingsession2=chargingsessionRepository.save(chargingsession);
			return ResponseEntity.ok(chargingsession2);
}
else
{
	return 	ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : ChargingSessionid Not Found => "+id);
}
}
@DeleteMapping("/{id}")
public ResponseEntity<Chargingsession> deleteChargingSession(@PathVariable("id")Long id)
{
if(chargingsessionRepository.existsById(id))
{
chargingsessionRepository.deleteById(id);
return ResponseEntity.noContent().build();
}
return ResponseEntity.notFound().build();
}
}