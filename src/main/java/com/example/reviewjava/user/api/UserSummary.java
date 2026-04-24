package com.example.reviewjava.user.api;

import java.util.UUID;

public record UserSummary(UUID id, String name, String email) {
}
