package com.example.controller;

import com.example.service.UserrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private UserrService userrService;

    @GetMapping("/adminhomepage")
    public String adminHome(Model model) {
        if (!isAdmin()) {
            return "redirect:/index";
        }

        String admin = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("admin", admin);
        return "adminhomepage";
    }

    @GetMapping("/adminusers")
    public String getAllUserrs(Model model) {
        if (!isAdmin()) {
            return "redirect:/index";
        }

        model.addAttribute("userList", userrService.getAllUserrs());
        return "adminusers";
    }

    private boolean isAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.isAuthenticated() &&
               auth.getAuthorities().stream()
                   .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
    }
}
