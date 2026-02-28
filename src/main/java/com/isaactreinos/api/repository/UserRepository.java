package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.User;
import com.isaactreinos.api.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByIdAndRole(Long id, UserRole role);
}
