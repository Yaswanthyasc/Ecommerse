package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller; // Use @Controller for web views
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.model.Userr;
import com.example.repository.UserRepository;

@Controller // Change to @Controller
public class RegisterController {
	
	@Autowired
	UserRepository ur;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/req/signup") // Removed consumes="application/json"
	public String createUserr(@ModelAttribute Userr userr, RedirectAttributes ra) {
	    
	    // Check if the username or email already exists to prevent duplicates
	    if (ur.findByUsername(userr.getUsername()).isPresent() ) {
	        ra.addFlashAttribute("error", "Username or email already exists.");
	        return "redirect:/req/signup";
	    }

	    userr.setPassword(passwordEncoder.encode(userr.getPassword()));
	    
	    ur.save(userr);
	    
	    ra.addFlashAttribute("success", "Signup successful! Please log in.");
	    return "redirect:/req/login";
	}
}