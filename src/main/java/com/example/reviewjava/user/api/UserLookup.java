package com.example.reviewjava.user.api;

import java.util.UUID;

public interface UserLookup {

    UserSummary getRequiredUser(UUID userId);
}
