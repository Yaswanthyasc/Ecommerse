package com.example.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.model.Userr;
import com.example.repository.UserRepository;

@Service
public class UserService  implements UserDetailsService
{
	@Autowired
	UserRepository ur;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    Optional<Userr> user = ur.findByUsername(username);
	    if (user.isPresent()) {
	        Userr userObj = user.get();
	        return User.builder()
	                .username(userObj.getUsername())
	                .password(userObj.getPassword())
	                .roles(userObj.getRole().toString()) // ✅ This returns "ADMIN"
	                .build();
	    } else {
	        throw new UsernameNotFoundException(username);
	    }
	

	}

	public Optional<Userr> getUserDetails(String username) {
		// TODO Auto-generated method stub
		return ur.findByUsername(username);
	}

	public Userr saveUser(Userr existingUser) {
		return ur.save(existingUser);
		// TODO Auto-generated method stub
		
	}

	public Optional<Userr> getUserById(int id) {
		// TODO Auto-generated method stub
		return ur.findById(id);
	}
	


}
