package com.example.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.model.Cart;
import com.example.model.CartItemDTO;
import com.example.model.Product;
import com.example.model.Userr;
import com.example.service.CartService;
import com.example.service.ProductService;
import com.example.service.UserrService;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserrService userrService;

    @Autowired
    private ProductService productService;

    private Optional<Userr> getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return Optional.empty();
        }
        return userrService.getUserByUsername(auth.getName());
    }

    @PostMapping("/addToCart")
    @ResponseBody
    public ResponseEntity<String> addToCart(@RequestParam("productId") int productId) {
        Optional<Userr> optionalUser = getAuthenticatedUser();
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated");
        }

        Userr user = optionalUser.get();
        Cart cart = cartService.getCartDetailsByUserIdAndProductId(user.getId(), productId);

        if (cart != null) {
            cart.setQuantity(cart.getQuantity() + 1);
        } else {
            cart = new Cart(user.getId(), productId, 1);
        }

        cartService.addCart(cart);
        return ResponseEntity.ok("✅ Item added to cart successfully!");
    }

    @GetMapping("/cart")
    public String viewCart(Model model) {
        Optional<Userr> optionalUser = getAuthenticatedUser();
        if (optionalUser.isEmpty()) {
            return "redirect:/req/login";
        }

        Userr user = optionalUser.get();
        List<Cart> cartItems = cartService.getAllCartItemsByUserrId(user.getId());
        List<CartItemDTO> cartItemDTOs = new ArrayList<>();

        for (Cart cart : cartItems) {
            Product product = productService.getProductById(cart.getProductId());
            if (product != null) {
                cartItemDTOs.add(new CartItemDTO(cart, product));
            }
        }

        model.addAttribute("cartItems", cartItemDTOs);
        model.addAttribute("user", user);
        return "cart";
    }

    @GetMapping("/checkout")
    public String checkout(Model model) {
        Optional<Userr> optionalUser = getAuthenticatedUser();
        if (optionalUser.isEmpty()) {
            return "redirect:/req/login";
        }

        model.addAttribute("user", optionalUser.get());
        return "checkout";
    }

    @PostMapping("/deleteCartItem")
    @ResponseBody
    public ResponseEntity<String> deleteCartItem(@RequestParam("cartId") int cartId) {
        boolean deleted = cartService.deleteCartItem(cartId);
        return deleted
            ? ResponseEntity.ok("Item successfully deleted")
            : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not deleted");
    }
}
