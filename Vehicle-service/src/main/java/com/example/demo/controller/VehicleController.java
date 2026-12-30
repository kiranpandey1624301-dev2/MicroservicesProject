package com.example.demo.controller;

import java.util.List;


import org.springframework.data.web.JsonPath;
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

import com.example.demo.client.UserClient;
import com.example.demo.dao.VehicleRepository;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Vehicle;

import feign.FeignException;
@CrossOrigin(origins = "*")
@RequestMapping("/vehicles")
@RestController
public class VehicleController {

	private final VehicleRepository vehicleRepository;
private final UserClient userClient;

	
public VehicleController(VehicleRepository vehicleRepository, UserClient userClient) {
	super();
	this.vehicleRepository = vehicleRepository;
	this.userClient = userClient;
}

@PostMapping
public ResponseEntity<?> save(@RequestBody Vehicle vehicle)
{
	Long user=vehicle.getUserid();
	try {
		
		UserDto userDto=userClient.UserfindById(user);
	}catch(FeignException.NotFound e)
	{
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : User Id Not Found => "+user);	
	}
Vehicle vehicle2=vehicleRepository.save(vehicle);
return new ResponseEntity<>(vehicle2,HttpStatus.CREATED);
}

@GetMapping("/{id}")
public ResponseEntity<?> findvehicleById(@PathVariable("id")Long id)
{
Vehicle vehicle=vehicleRepository.findById(id).orElse(null);
if(vehicle==null)
{
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : vehicle Id Not Found => "+id);	
}
return ResponseEntity.ok(vehicle);
}

@GetMapping
public ResponseEntity<List<Vehicle>> findAll()
{
List<Vehicle> list=vehicleRepository.findAll();
return ResponseEntity.ok(list);
}



@PutMapping("/{id}")
public ResponseEntity<?> UpdateVehicle(@PathVariable("id")Long id,@RequestBody Vehicle vehicle)
{
if(vehicleRepository.existsById(id))
{
	long user =vehicle.getUserid();
	try 
	{
		UserDto userDto=userClient.UserfindById(user);
	}
	catch(FeignException.NotFound e)
	{
	     return ResponseEntity.status(HttpStatus.NOT_FOUND)
                 .body("Error: userid Not Found => " + user);
	}
	vehicle.setId(id);
	 Vehicle vehicle2 =vehicleRepository.save(vehicle);
	 return ResponseEntity.ok(vehicle);
}
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Vehicle Id Not Found => "+id);	
}

@DeleteMapping("/{id}")
public ResponseEntity<?> deletevehicle(@PathVariable("id")Long id)
{
if(vehicleRepository.existsById(id))
{
vehicleRepository.deleteById(id);
return ResponseEntity.noContent().build();
}
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Vehicle Id Not Found => "+id);
}
}



























/*
@PutMapping("/{id}")
public ResponseEntity<?> UpdateVehicle(@PathVariable("id")Long id,@RequestBody Vehicle vehicle)
{
if(vehicleRepository.existsById(id))
{
	long user =vehicle.getUserid();
	try {
		
		//ager user nhi milta too feignclient FeignException.NotFound throw kerta hai 
		UserDto userDto=userClient.UserfindById(user);
		
	Isliye yeh condition meaning less hai.  
	if(userDto==null)
	{
	
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : User Id Not found"+user);
	}
	
	}catch(FeignException.NotFound e)
	{
	     return ResponseEntity.status(HttpStatus.NOT_FOUND)
                 .body("Error: userid Not Found => " + user);
	}
	vehicle.setId(id);
	 Vehicle vehicle2 =vehicleRepository.save(vehicle);
	 return ResponseEntity.ok(vehicle);
}
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Vehicle Id Not Found");	
}
*/