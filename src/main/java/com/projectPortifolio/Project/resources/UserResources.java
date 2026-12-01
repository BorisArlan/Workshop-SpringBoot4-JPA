package com.projectPortifolio.Project.resources;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectPortifolio.Project.entites.User;

@RestController
@RequestMapping(value = "/user")
public class UserResources {
	@GetMapping
	public ResponseEntity<User> findAll(){
		User u = new User(1L, "Maria", "maria@gmail.com", "75999999", "1234");
		return ResponseEntity.ok().body(u);
	}
}
