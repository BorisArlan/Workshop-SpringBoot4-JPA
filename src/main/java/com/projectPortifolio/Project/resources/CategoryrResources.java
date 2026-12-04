package com.projectPortifolio.Project.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectPortifolio.Project.entites.Category;
import com.projectPortifolio.Project.entites.Order;
import com.projectPortifolio.Project.entites.User;
import com.projectPortifolio.Project.services.CategoryService;
import com.projectPortifolio.Project.services.OrderService;

@RestController
@RequestMapping(value = "/categories")
public class CategoryrResources {
	
	@Autowired
	private CategoryService service;
	
	@GetMapping
	public ResponseEntity<List<Category>> findAll(){
		List<Category> obj = service.findAll();
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Category> findById(@PathVariable Long id){
		Category obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	
	}
}
