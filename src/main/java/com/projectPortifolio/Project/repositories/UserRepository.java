package com.projectPortifolio.Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectPortifolio.Project.entites.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
