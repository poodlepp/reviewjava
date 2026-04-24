package com.example.reviewjava.user.application;

import com.example.reviewjava.user.api.UserLookup;
import com.example.reviewjava.user.api.UserSummary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserLookupFacade implements UserLookup {

    private final UserQueryService userQueryService;

    @Override
    public UserSummary getRequiredUser(java.util.UUID userId) {
        return userQueryService.getById(userId).toSummary();
    }
}
