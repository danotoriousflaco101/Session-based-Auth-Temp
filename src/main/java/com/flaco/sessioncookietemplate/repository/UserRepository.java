package com.flaco.sessioncookietemplate.repository;

import com.flaco.sessioncookietemplate.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // trovare cliente x username
    Optional<User> findByUsername(String username);
}