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

import com.example.demo.Client.ChargingsessionClient;
import com.example.demo.Client.UserClient;
import com.example.demo.dao.billingRepository;
import com.example.demo.dto.chargingsessionDto;
import com.example.demo.dto.userDto;
import com.example.demo.model.Billing;

import feign.FeignException;
@CrossOrigin(origins = "*")
@RequestMapping("/billings")
@RestController
public class billingController {

	private final billingRepository billingRepository;
	private final UserClient userClient;
	private final ChargingsessionClient chargingsessionClient;
	public billingController(com.example.demo.dao.billingRepository billingRepository, UserClient userClient,
			ChargingsessionClient chargingsessionClient) {
		super();
		this.billingRepository = billingRepository;
		this.userClient = userClient;
		this.chargingsessionClient = chargingsessionClient;
	}
	@PostMapping
	public ResponseEntity<?> save(@RequestBody  Billing billing)
	{
		Long user=billing.getUserid();
		try 
		{
			userDto userDto = userClient.findUserById(user);
		}
		catch(FeignException.NotFound e)
		{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : Userid not found => " +user);
				
		}
		Long charginsession=billing.getSessionid();
		try 
		{
		chargingsessionDto chargingsessionDto = chargingsessionClient.findChargingsessionByid(charginsession);
		}
		catch(FeignException.NotFound e)
		{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : chargingsessionid not found => " +charginsession);
				
		}
		billing.setBillingDate(LocalDate.now());
		Billing billing2=billingRepository.save(billing); 
		return new ResponseEntity<>(billing2,HttpStatus.CREATED);
			}
	@GetMapping("/{id}")
	public ResponseEntity<?> findbillingById(@PathVariable("id")Long id)
	{
	Billing billing=billingRepository.findById(id).orElse(null);
	if(billing==null)
	{
return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : billingid not found => " +id);
		
	}
	return ResponseEntity.ok(billing);
	}
	
	@GetMapping
	public ResponseEntity<List<Billing>> findAll()
	{
		List<Billing> list=billingRepository.findAll();
		return ResponseEntity.ok(list);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> UpdateBilling(@PathVariable("id")Long id,@RequestBody Billing billing)
	{
		if(billingRepository.existsById(id))
		{
		
		Long user=billing.getUserid();
		try 
		{
			userDto userDto = userClient.findUserById(user);
		}
		catch(FeignException.NotFound e)
		{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : Userid not found => " +user);
				
		}
		Long charginsession=billing.getSessionid();
		try 
		{
		chargingsessionDto chargingsessionDto = chargingsessionClient.findChargingsessionByid(charginsession);
		}
		catch(FeignException.NotFound e)
		{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : chargingsessionid not found => " +charginsession);
		}
	billing.setId(id);
	Billing billing2=billingRepository.save(billing);
	return ResponseEntity.ok(billing2);
	} 
		else
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" Error : billingid not found => " +id);			
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Billing> deleteBilling(@PathVariable("id") Long id)
	{
		if(billingRepository.existsById(id))
		{
			billingRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
		
	}

}
