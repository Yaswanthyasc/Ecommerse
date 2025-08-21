package com.example.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.model.Userr;
import com.example.service.UserrService;

@Controller
public class AdminController {
	
	@Autowired
	UserrService us;
	
	
	
	@GetMapping("/adminhomepage")
	public String adminHome( Model model)
	{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/req/login"; // Redirect to login page if not authenticated
        }
        String admin=authentication.getName();
        model.addAttribute("admin", admin);
		return "adminhomepage";
	}
	
	
	@GetMapping("/adminusers")
	public String getAllUserrs(Model model)
	{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/req/login"; // Redirect to login page if not authenticated
        }
        model.addAttribute("userList",us.getAllUserrs());
        return "adminusers";
        
	}
	

}
