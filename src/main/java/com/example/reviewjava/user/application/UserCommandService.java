package com.example.reviewjava.user.application;

import com.example.reviewjava.common.domain.BusinessRuleViolationException;
import com.example.reviewjava.user.domain.User;
import com.example.reviewjava.user.domain.UserRepository;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandService {

    private final UserRepository userRepository;

    public UserResponse create(CreateUserRequest request) {
        var normalizedEmail = request.email().trim().toLowerCase(Locale.ROOT);
        userRepository.findByEmail(normalizedEmail)
                .ifPresent(existing -> {
                    throw new BusinessRuleViolationException("User email already exists: " + normalizedEmail);
                });

        var user = User.create(request.name(), normalizedEmail);
        return UserResponse.from(userRepository.save(user));
    }
}
