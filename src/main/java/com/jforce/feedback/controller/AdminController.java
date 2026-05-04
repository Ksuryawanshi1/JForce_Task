package com.jforce.feedback.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.model.Role;
import com.jforce.feedback.service.FeedbackService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AdminController {

    private final FeedbackService feedbackService;

    @GetMapping("/admin/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/login";
        }

        model.addAttribute("feedbacks", feedbackService.findAll());
        return "admin-dashboard";
    }

    @GetMapping("/admin/feedback/{id}")
    public String viewFeedback(@PathVariable Long id,
                               @RequestParam(required = false) Integer serial,
                               HttpSession session,
                               Model model) {
        if (!SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/login";
        }

        Feedback feedback = feedbackService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        model.addAttribute("feedback", feedback);
        model.addAttribute("serial", serial);
        return "view-feedback";
    }

    @GetMapping("/admin/feedback/{id}/edit")
    public String editFeedback(@PathVariable Long id, HttpSession session, Model model) {
        if (!SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/login";
        }

        Feedback feedback = feedbackService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        model.addAttribute("feedback", feedback);
        return "admin-form";
    }

    @PostMapping("/admin/feedback/{id}/edit")
    public String updateFeedback(@PathVariable Long id,
                                 @RequestParam String message,
                                 HttpSession session,
                                 Model model) {
        if (!SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/login";
        }
        if (message == null || message.trim().isEmpty()) {
            model.addAttribute("error", "Feedback cannot be empty.");
            return editFeedback(id, session, model);
        }

        feedbackService.updateFeedback(id, message);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/feedback/{id}/delete")
    public String deleteFeedback(@PathVariable Long id, HttpSession session) {
        if (!SessionHelper.hasRole(session, Role.ADMIN)) {
            return "redirect:/login";
        }

        feedbackService.delete(id);
        return "redirect:/admin/dashboard";
    }
}
