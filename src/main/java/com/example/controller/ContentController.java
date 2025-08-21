package com.example.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class ContentController 
{
	@GetMapping("/req/login")
	public String login()
	{
		return "login";
	}
	
	@GetMapping("/req/signup")
	public String signup()
	{
		return "signup";
	}
	@GetMapping("/")
	public String redirectToIndex() {
	    return "redirect:/index";
	}

	@GetMapping("/index")
	public String showIndexPage() {
	    return "index"; // This should match your index.html in templates
	}
	
	@GetMapping("/success")
	public String success()
	{
		return "success";
	}
	@GetMapping("/about")
	public String about(Model model,Principal principal)
	{
		model.addAttribute("user",principal.getName());
		return "about";
	}
	
	

}
