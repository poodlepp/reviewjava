package com.example.reviewjava.user.infrastructure;

import com.example.reviewjava.user.domain.User;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface UserJpaRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
}
