package com.kalpana.employeemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kalpana.employeemanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
