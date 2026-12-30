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
import org.springframework.web.service.annotation.PutExchange;

import com.example.demo.Client.ChargingsessionClient;
import com.example.demo.Client.StationClient;
import com.example.demo.Client.UserClient;
import com.example.demo.dao.FeedbackRepository;
import com.example.demo.dto.ChargingsessionDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.stationDto;
import com.example.demo.model.FeedBack;

import feign.FeignException;
import jakarta.ws.rs.Path;
@CrossOrigin(origins = "*")
@RequestMapping("/feedbacks")
@RestController
public class FeedbackController {

	private final FeedbackRepository feedbackRepository;
	private final UserClient userClient;
	private final StationClient stationClient;
	private final ChargingsessionClient chargingsessionClient;
	public FeedbackController(FeedbackRepository feedbackRepository, UserClient userClient, StationClient stationClient,
			ChargingsessionClient chargingsessionClient) {
		super();
		this.feedbackRepository = feedbackRepository;
		this.userClient = userClient;
		this.stationClient = stationClient;
		this.chargingsessionClient = chargingsessionClient;
	}
	@PostMapping
	public ResponseEntity<?> save(@RequestBody FeedBack feedBack)
	{
		Long user = feedBack.getUserid();
		try {
			UserDto userDto=userClient.findUserById(user);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : userid Not Found => "+user);
		}
		
		Long session=feedBack.getSessionid();
		try {
			ChargingsessionDto chargingsessionDto=chargingsessionClient.findChargingsessionByid(session);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : sessionid Not Found => "+session);
		}
		
		Long station=feedBack.getStationid();
		try
		{
			stationDto stationDto=stationClient.findStationBYId(station);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : stationid Not Found => "+station);
		}
		feedBack.setFeedbackDate(LocalDate.now());
		FeedBack feedBack2=feedbackRepository.save(feedBack);
		return new ResponseEntity<>(feedBack2,HttpStatus.CREATED);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findfeedBackByid(@PathVariable("id")Long id)
	{
		FeedBack feedBack=feedbackRepository.findById(id).orElse(null);
		if(feedBack==null)
		{
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : Feedback Id Not Found => "+id);
		}
		return ResponseEntity.ok(feedBack);
	}
	
	@GetMapping
	public ResponseEntity<List<FeedBack>> findAll()
	{
		List<FeedBack> list=feedbackRepository.findAll();
		return ResponseEntity.ok(list);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> UpdateFeedBack(@PathVariable("id")Long id,@RequestBody FeedBack feedBack)
	{
		if(feedbackRepository.existsById(id))
		{
		Long user = feedBack.getUserid();
		try {
			UserDto userDto=userClient.findUserById(user);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : userid Not Found => "+user);
		}
		
		Long session=feedBack.getSessionid();
		try {
			ChargingsessionDto chargingsessionDto=chargingsessionClient.findChargingsessionByid(session);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : sessionid Not Found => "+session);
		}
		
		Long station=feedBack.getStationid();
		try
		{
			stationDto stationDto=stationClient.findStationBYId(station);
		}
		catch(FeignException.NotFound e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : stationid Not Found => "+station);
		}
		
		feedBack.setId(id);
		FeedBack feedBack2 =feedbackRepository.save(feedBack);
		return ResponseEntity.ok(feedBack2);
		}
		else
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : FeedBack id Not Found => "+id);
				
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<FeedBack> DeleteFeedBack(@PathVariable("id")Long id)
	{
		if(feedbackRepository.existsById(id))
		{
			feedbackRepository.deleteById(id);
		return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

}
