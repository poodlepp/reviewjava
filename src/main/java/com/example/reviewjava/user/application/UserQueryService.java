package com.example.reviewjava.user.application;

import com.example.reviewjava.common.domain.NotFoundException;
import com.example.reviewjava.user.domain.User;
import com.example.reviewjava.user.domain.UserRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryService {

    private final UserRepository userRepository;

    public UserResponse getById(UUID userId) {
        return UserResponse.from(getRequiredEntity(userId));
    }

    public User getRequiredEntity(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found: " + userId));
    }
}
