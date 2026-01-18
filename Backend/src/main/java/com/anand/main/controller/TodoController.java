package com.anand.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anand.main.model.Todo;
import com.anand.main.service.TodoService;

@RestController
@RequestMapping("/todo")
@CrossOrigin(origins = "http://localhost:5173")
public class TodoController {
	
	@Autowired
	private TodoService service;
	
	@GetMapping
	public List<Todo> getAllTodo(){
		return service.getAllTodo();
	}
	@PostMapping
	public Todo createTodo(@RequestBody Todo todo) {
		return service.createTodo(todo);
	}
	@DeleteMapping("{id}")
	public void deleteTodo(@PathVariable("id") Long id) {
		service.deleteTodo(id);
	}
	@PutMapping("{id}")
	public void updateTodo(@PathVariable("id") Long id ,@RequestBody Todo todo) throws Exception {
		service.updateTodo(id, todo);
	}
}
