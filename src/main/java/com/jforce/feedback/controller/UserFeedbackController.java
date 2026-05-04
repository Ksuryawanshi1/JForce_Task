package com.jforce.feedback.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.model.Role;
import com.jforce.feedback.service.FeedbackService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserFeedbackController {

    private final FeedbackService feedbackService;

    @GetMapping("/feedback")
    public String feedbackPage(@RequestParam(defaultValue = "add") String mode,
                               @RequestParam(required = false) Long feedbackId,
                               HttpSession session,
                               Model model) {
        if (!SessionHelper.hasRole(session, Role.USER)) {
            return "redirect:/login";
        }

        AppUser user = SessionHelper.currentUser(session);
        model.addAttribute("user", user);
        model.addAttribute("feedbacks", feedbackService.findByUser(user));
        model.addAttribute("mode", mode);

        if ("edit".equals(mode) && feedbackId != null) {
            Feedback selectedFeedback = feedbackService.findByIdAndUser(feedbackId, user)
                    .orElse(null);
            model.addAttribute("selectedFeedback", selectedFeedback);
        }
        return "feedback";
    }

    @PostMapping("/feedback/add")
    public String addFeedback(@RequestParam String message, HttpSession session, Model model) {
        if (!SessionHelper.hasRole(session, Role.USER)) {
            return "redirect:/login";
        }
        if (message == null || message.trim().isEmpty()) {
            model.addAttribute("error", "Please write your feedback.");
            return feedbackPage("add", null, session, model);
        }

        feedbackService.addUserFeedback(SessionHelper.currentUser(session), message);
        return "redirect:/feedback?success=added";
    }

    @PostMapping("/feedback/edit")
    public String editFeedback(@RequestParam Long feedbackId,
                               @RequestParam String message,
                               HttpSession session,
                               Model model) {
        if (!SessionHelper.hasRole(session, Role.USER)) {
            return "redirect:/login";
        }
        if (message == null || message.trim().isEmpty()) {
            model.addAttribute("error", "Please write your feedback.");
            return feedbackPage("edit", feedbackId, session, model);
        }

        feedbackService.updateUserFeedback(feedbackId, SessionHelper.currentUser(session), message);
        return "redirect:/feedback?mode=edit&feedbackId=" + feedbackId + "&success=updated";
    }
}
