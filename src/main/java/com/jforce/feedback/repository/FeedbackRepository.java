package com.jforce.feedback.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByUserOrderByCreatedDateDesc(AppUser user);

    Optional<Feedback> findByIdAndUser(Long id, AppUser user);
}
