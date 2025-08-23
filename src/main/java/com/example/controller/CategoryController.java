package com.example.controller;
 
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
 
 
import com.example.model.Category;
import com.example.model.Product;
import com.example.service.CategoryService;
import com.example.service.ProductService;
 
 
@Controller
public class CategoryController {
 
    private final CategoryService categoryService;
 
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    
    @Autowired
    ProductService productService;
 
    @GetMapping("/admincategories")
    public String listCategories(Model model) {
    	  Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

  	    // Check if user has ADMIN role
  	    boolean isAdmin = authentication.getAuthorities().stream()
  	                        .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

  	    if (!isAdmin) {
  	        return "redirect:/index"; // or any error page
  	    }
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admincategories";
    }
 
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new Category());
        return "category-form";
    }
 
    @PostMapping("/categories/add")
    public String saveCategory(@ModelAttribute Category category) {
    	  Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    	    // Check if user has ADMIN role
    	    boolean isAdmin = authentication.getAuthorities().stream()
    	                        .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

    	    if (!isAdmin) {
    	        return "redirect:/index"; // or any error page
    	    }
    	
        categoryService.addCategory(category);
        return "redirect:/admincategories";
    }
    
    @PostMapping("/categories/edit/{id}")
    public String updateCategory(@PathVariable int id, Model model, @ModelAttribute Category category) {
    	 Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

 	    // Check if user has ADMIN role
 	    boolean isAdmin = authentication.getAuthorities().stream()
 	                        .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

 	    if (!isAdmin) {
 	        return "redirect:/index"; // or any error page
 	    }
 	   categoryService.updateCategory(id,category);
    	
        return "redirect:/admincategories";
    }
 
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable int id) {
    	  Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    	    // Check if user has ADMIN role
    	    boolean isAdmin = authentication.getAuthorities().stream()
    	                        .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

    	    if (!isAdmin) {
    	        return "redirect:/index"; // or any error page
    	    }
    	
        categoryService.deleteCategoryById(id);
        categoryService.deleteCategoryAndProducts(id); 
        
        
        return "redirect:/admincategories";
    }
}
 
 