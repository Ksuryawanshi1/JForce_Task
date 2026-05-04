package com.jforce.feedback.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.repository.FeedbackRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public List<Feedback> findAll() {
        return feedbackRepository.findAll();
    }

    public List<Feedback> findByUser(AppUser user) {
        return feedbackRepository.findByUserOrderByCreatedDateDesc(user);
    }

    public Optional<Feedback> findById(Long id) {
        return feedbackRepository.findById(id);
    }

    public Optional<Feedback> findByIdAndUser(Long id, AppUser user) {
        return feedbackRepository.findByIdAndUser(id, user);
    }

    public Feedback addUserFeedback(AppUser user, String message) {
        Feedback feedback = new Feedback();
        feedback.setUser(user);
        feedback.setMessage(message.trim());
        feedback.setCreatedDate(LocalDate.now());
        return feedbackRepository.save(feedback);
    }

    public Feedback updateUserFeedback(Long id, AppUser user, String message) {
        Feedback feedback = feedbackRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        feedback.setMessage(message.trim());
        return feedbackRepository.save(feedback);
    }

    public Feedback updateFeedback(Long id, String message) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        feedback.setMessage(message.trim());
        return feedbackRepository.save(feedback);
    }

    public void delete(Long id) {
        feedbackRepository.deleteById(id);
    }
}
