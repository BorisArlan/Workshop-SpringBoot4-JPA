package com.projectPortifolio.Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectPortifolio.Project.entites.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
