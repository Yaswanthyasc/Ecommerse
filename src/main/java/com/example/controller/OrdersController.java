package com.example.controller;

import com.example.model.*;
import com.example.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private UserrService userrService;

    @Autowired
    private CartService cartService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ProductService productService;

    @PostMapping("/placeOrder")
    public String placeOrder(@RequestParam("name") String fullName,
                             @RequestParam("address") String address,
                             @RequestParam("phone") String phone,
                             @RequestParam("payment") String payment,
                             @RequestParam String cardNumber,
                             @RequestParam String expiry,
                             @RequestParam String cvv,
                             @RequestParam String upiId,
                             Principal principal) {

        if (principal == null) {
            return "redirect:/req/login";
        }

        String username = principal.getName();
        Optional<Userr> userOpt = userrService.getUserByUsername(username);
        if (userOpt.isEmpty()) {
            return "redirect:/index";
        }

        Userr user = userOpt.get();
        List<Cart> cartItems = cartService.getAllCartItemsByUserrId(user.getId());

        double totalAmount = 0;
        for (Cart cart : cartItems) {
            Product product = productService.getProductById(cart.getProductId());
            if (product != null) {
                int newStock = Math.max(product.getStockQuantity() - cart.getQuantity(), 0);
                product.setStockQuantity(newStock);
                productService.addProduct(product);
                totalAmount += cart.getQuantity() * product.getPrice();
            }
        }

        Orders order = new Orders();
        order.setUserId(user.getId());
        order.setAmount(totalAmount);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.DELIVERED);

        Orders savedOrder = ordersService.addOrder(order);
        if (savedOrder != null) {
            Payment paymentRecord = paymentService.addPayment(
                    new Payment(savedOrder.getOrderId(), totalAmount, LocalDateTime.now(), PaymentStatus.COMPLETED));

            if (paymentRecord != null) {
                String status = cartService.deleteAllCartItemsUsingUserrId(user.getId());
                if (status != null) {
                    return "success";
                }
            }
        }

        return "cart";
    }

    @GetMapping("/adminorders")
    public String getAllOrders(Model model, Principal principal) {
        if (!isAdmin()) {
            return "redirect:/index";
        }

        model.addAttribute("orderList", ordersService.getAllOrders());
        return "adminorders";
    }

    @GetMapping("/userorders")
    public String getUserOrders(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/index";
        }

        String username = principal.getName();
        Optional<Userr> userOpt = userrService.getUserByUsername(username);

        if (userOpt.isPresent()) {
            Userr user = userOpt.get();
            model.addAttribute("user", user);
            model.addAttribute("orderList", ordersService.getOrdersByUserId(user.getId()));
            return "myorders";
        }

        return "redirect:/index";
    }

   
    private boolean isAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
    }
}
