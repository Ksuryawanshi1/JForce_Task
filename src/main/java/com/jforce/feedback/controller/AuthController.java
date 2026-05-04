package com.jforce.feedback.controller;

import java.util.Optional;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Role;
import com.jforce.feedback.service.AuthService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping({"/", "/login"})
    public String loginPage(HttpSession session) {
        if (SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/admin/dashboard";
        }
        if (SessionHelper.hasRole(session, Role.USER)) {
            return "redirect:/feedback";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        Optional<AppUser> user = authService.login(username, password);
        if (!user.isPresent()) {
            model.addAttribute("error", "Invalid username or password.");
            return "login";
        }

        session.setAttribute("loggedUser", user.get());
        if (user.get().getRole() == Role.ADMIN) {
            return "redirect:/admin/dashboard";
        }
        return "redirect:/feedback";
    }

    @GetMapping("/register")
    public String registerPage(HttpSession session, Model model) {
        if (SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/admin/dashboard";
        }
        if (SessionHelper.hasRole(session, Role.USER)) {
            return "redirect:/feedback";
        }
        model.addAttribute("role", Role.USER);
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           HttpSession session,
                           Model model) {
        if (SessionHelper.isLoggedIn(session)) {
            return "redirect:/login";
        }

        String error = authService.register(username, email, password, confirmPassword);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("role", Role.USER);
            return "register";
        }

        model.addAttribute("success", "Registration successful. Please login.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
