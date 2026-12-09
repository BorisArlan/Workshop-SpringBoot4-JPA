package com.projectPortifolio.Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectPortifolio.Project.entites.OrderItem;
import com.projectPortifolio.Project.entites.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK>{

}
