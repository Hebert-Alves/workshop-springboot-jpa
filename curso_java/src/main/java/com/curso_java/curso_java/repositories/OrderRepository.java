package com.curso_java.curso_java.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.curso_java.curso_java.entities.User;
import com.curso_java.curso_java.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
}
