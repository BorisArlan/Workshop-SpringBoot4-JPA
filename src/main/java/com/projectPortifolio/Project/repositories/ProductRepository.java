package com.projectPortifolio.Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectPortifolio.Project.entites.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
