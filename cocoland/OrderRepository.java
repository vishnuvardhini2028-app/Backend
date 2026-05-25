package com.example.cocoland.reop;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cocoland.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}