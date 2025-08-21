package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Userr;
import com.example.repository.UserRepository;

@Service
public class UserrService 
{
	@Autowired
	UserRepository userRepo;

	public Optional<Userr> getUserByUsername(String username) {
		return userRepo.findByUsername(username);
	}

	public List<Userr> getAllUserrs() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}
	
	

}
