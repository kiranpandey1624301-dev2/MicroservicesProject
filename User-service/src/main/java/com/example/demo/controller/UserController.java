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

import com.example.demo.dao.UserRepository;
import com.example.demo.model.User;
@CrossOrigin(origins = "*")
@RequestMapping("/users")
@RestController
public class UserController {
private final UserRepository userRepository;

public UserController(UserRepository userRepository) {
	super();
	this.userRepository = userRepository;
}
@PostMapping
public ResponseEntity<?> save(@RequestBody User user)
{
User user2=userRepository.save(user);
return new ResponseEntity<>(user2,HttpStatus.CREATED);
}

@GetMapping("/{id}")
public ResponseEntity<?> findUserById(@PathVariable("id") Long id)
{
	User user =userRepository.findById(id).orElse(null);
if(user==null)
{
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error:User Not Found ");
}
return ResponseEntity.ok(user);
}

@GetMapping
public ResponseEntity<List<User>> findAll()
{
List<User> list=userRepository.findAll();
return ResponseEntity.ok(list);
}


@PutMapping("/{id}")
public ResponseEntity<?> updateUserById(@RequestBody User user , @PathVariable("id")Long id)
{
if(userRepository.existsById(id))
{
user.setId(id);
User user2=userRepository.save(user);
return ResponseEntity.ok(user2);
}
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : User Id Not Found");
}



@DeleteMapping("/{id}")
public ResponseEntity<User> deletById(@PathVariable("id")Long id)
{
if(userRepository.existsById(id))
{
userRepository.deleteById(id);
return ResponseEntity.noContent().build();
}
return ResponseEntity.notFound().build();
}
}
