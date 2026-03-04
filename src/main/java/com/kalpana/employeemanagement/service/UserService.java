package com.kalpana.employeemanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.kalpana.employeemanagement.entity.User;
import com.kalpana.employeemanagement.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public List<User> getAllUser() {
		return userRepository.findAll();
	}
	
	public User getEmployeeById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
	
	public User createUser(User user) {
		return userRepository.save(user);
	}
	
	public User updateUser(Long id, User user) {
		User existingUser = userRepository.findById(id)
		        .orElseThrow(() -> new RuntimeException("User Not Found"));
				
				existingUser.setName(user.getName());
				existingUser.setEmail(user.getEmail());
		
		return userRepository.save(existingUser);
	}
	
	public void deleteUser(Long id) {
		User existingUser = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		userRepository.delete(existingUser);
	}
}
