package com.example.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.model.Product;
import com.example.repository.ProductRepo;
import com.example.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class ProuductController {

	@Autowired
	ProductService ps;

	@PostMapping("/products/add")
	public String addProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {

		if (!isAdmin()) {
			return "redirect:/index"; // or any error page
		}

		Product p = ps.addProduct(product); 

		if (p != null) {
			redirectAttributes.addFlashAttribute("message", "Product added successfully!");
			return "redirect:/allproducts";
		}

		redirectAttributes.addFlashAttribute("error", "Failed to add product.");
		return "redirect:/allproducts";
	}

	@PostMapping("/products/edit/{id}")
	public String editProduct(@PathVariable("id") int id, @ModelAttribute Product product,
			RedirectAttributes redirectAttributes) {
		if (!isAdmin()) {
			return "redirect:/index"; // or any error page
		}

		String status = ps.update(id, product);

		if ("Updated".equals(status)) {
			redirectAttributes.addFlashAttribute("message", "Product updated successfully!");
		} else {
			redirectAttributes.addFlashAttribute("error", "Updates Failed ");

		}

		return "redirect:/allproducts";

	}

	@GetMapping("/product")
	public List<Product> getAllProductDeatails() {
		

		return ps.getAllProducts();
	}

	@GetMapping("/allproducts")
	public String allItems(Model model) {
		if (!isAdmin()) {
			return "redirect:/index"; // or any error page
		}

		List<Product> p = ps.getAllProducts();

		model.addAttribute("products", p);
		return "allproducts";

	}

	@GetMapping("/products")
	public String getProductDeatailsByCategoryId(@RequestParam("id") int categoryId, Model model,Principal principal) {

		 if (principal == null) {
	            return "redirect:/req/login";
	        }
		List<Product> listOfProducts = ps.getAllProductsById(categoryId);
		model.addAttribute("productsList", listOfProducts);
		model.addAttribute("user", principal.getName());
		return "products";

	}

	@GetMapping("/product/{id}")
	public Product getProductDeatails(@PathVariable("id") int productId) {
		return ps.getProductById(productId);
	}

	@GetMapping("/products/delete/{id}")
	public String deleteProduct(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {

		if (!isAdmin()) {
			return "redirect:/index"; // or any error page
		}
		String status = ps.deleteProducttById(id); // Your service method to delete by id
		if (status.equals("Product deleted")) {

			redirectAttributes.addFlashAttribute("message", "Product deleted successfully!");
			return "redirect:/allproducts"; // Redirect to the product list page
		}
		redirectAttributes.addFlashAttribute("error", "Product deleted Failed!");

		return "allproducts";
	}
	private boolean isAdmin() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return auth != null && auth.isAuthenticated()
				&& auth.getAuthorities().stream().anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
	}

}
