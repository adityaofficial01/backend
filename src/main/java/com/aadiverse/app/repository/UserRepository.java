package com.aadiverse.app.repository;

import com.aadiverse.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Method to check if email already exists in database it will be auto implemented by spring
    boolean existsByEmail(String email);

    //Method to find user by email
    Optional<User> findByEmail(String email);

    long countByActiveTrue();

    long countByActiveFalse();


}
