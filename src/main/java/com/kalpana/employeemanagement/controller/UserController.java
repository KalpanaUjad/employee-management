package com.kalpana.employeemanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kalpana.employeemanagement.service.UserService;
import com.kalpana.employeemanagement.entity.User;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private final UserService userService;
	
	// constructor injection
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping
	public List<User> getUser(){
		return userService.getAllUser();
	}
	
	@PostMapping
	public User addUser(@RequestBody User user) {
		return userService.createUser(user);
	}
	
	@GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getEmployeeById(id);
    }
	
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user) { 
		try {
			User updatedUser = userService.updateUser(id, user);
			return ResponseEntity.ok(updatedUser);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
		
	}
	@DeleteMapping("/check")
	public String checkDelete() {
	    return "DELETE works";
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id){
		userService.deleteUser(id);
		return ResponseEntity.ok("User deleted successfully");
	}
	
}
