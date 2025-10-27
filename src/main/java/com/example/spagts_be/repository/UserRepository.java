package com.example.spagts_be.repository;

import com.example.spagts_be.entity.Role;
import com.example.spagts_be.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("SELECT u FROM User u WHERE id = :id and role = :role")
    Optional<User> findByIdAndRole(@Param("id") Long id, @Param("role") Optional<Role> role);

}


