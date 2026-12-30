package com.example.demo.controller;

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

import com.example.demo.dao.StationRepository;
import com.example.demo.model.Station;
@CrossOrigin(origins = "*")
@RequestMapping("/stations")
@RestController
public class StationController {

	private final StationRepository stationRepository;

	public StationController(StationRepository stationRepository) {
		super();
		this.stationRepository = stationRepository;
	}
@PostMapping
public ResponseEntity<Station> save(@RequestBody Station station)
{
	Station station2=stationRepository.save(station);
return new ResponseEntity<>(station2,HttpStatus.CREATED);	
}

@GetMapping("/{id}")
public ResponseEntity<?> findStationBYId(@PathVariable("id")Long id)
{
Station station=stationRepository.findById(id).orElse(null);
if(station==null)
{
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Station Id Not Found => "+id);	
}
return ResponseEntity.ok(station);
}

@GetMapping
public ResponseEntity<List<Station>> findAllStation()
{
List<Station> list=stationRepository.findAll();
return 	ResponseEntity.ok(list);
}

@PutMapping("/{id}")
public ResponseEntity<Station> UpdateStation(@PathVariable("id")Long id,@RequestBody Station station)
{
if(stationRepository.existsById(id))
{
station.setId(id);
Station station2=stationRepository.save(station);	
return ResponseEntity.ok(station2); 
}
return ResponseEntity.notFound().build();
}
@DeleteMapping("/{id}")
public ResponseEntity<Station> deleteStation(@PathVariable("id")Long id)
{
if(stationRepository.existsById(id))
{
stationRepository.deleteById(id);
return ResponseEntity.noContent().build();
}
return ResponseEntity.notFound().build();
}
}
