package com.curso_java.curso_java.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.curso_java.curso_java.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
