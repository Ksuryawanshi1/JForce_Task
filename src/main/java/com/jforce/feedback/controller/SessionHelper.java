package com.jforce.feedback.controller;

import javax.servlet.http.HttpSession;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Role;

public final class SessionHelper {

    private SessionHelper() {
    }

    public static AppUser currentUser(HttpSession session) {
        return (AppUser) session.getAttribute("loggedUser");
    }

    public static boolean isLoggedIn(HttpSession session) {
        return currentUser(session) != null;
    }

    public static boolean hasRole(HttpSession session, Role role) {
        AppUser user = currentUser(session);
        return user != null && user.getRole() == role;
    }
}
