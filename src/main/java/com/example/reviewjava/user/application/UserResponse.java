package com.example.reviewjava.user.application;

import com.example.reviewjava.user.api.UserSummary;
import com.example.reviewjava.user.domain.User;
import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Instant createdAt) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getCreatedAt());
    }

    public UserSummary toSummary() {
        return new UserSummary(id, name, email);
    }
}
