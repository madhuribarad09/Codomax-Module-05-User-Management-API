package com.codomax.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codomax.usermanagement.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
