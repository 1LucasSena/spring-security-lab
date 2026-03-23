package com.lucassena.spring_security_lab.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails; 
import org.springframework.stereotype.Repository;

import com.lucassena.spring_security_lab.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<UserDetails> findByEmail(String username); 
}