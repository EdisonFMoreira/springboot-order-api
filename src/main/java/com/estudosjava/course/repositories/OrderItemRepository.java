package com.estudosjava.course.repositories;

import com.estudosjava.course.entities.OrderItem;
import com.estudosjava.course.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {



}
