package com.anand.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anand.main.model.Todo;
import com.anand.main.repository.TodoRepository;
@Service
public class TodoService {
	@Autowired
	private TodoRepository todorepo;
	
	public List<Todo> getAllTodo(){
		return todorepo.findAll();
	}
	public Todo createTodo(Todo todo) {
		return todorepo.save(todo);
	}
	public void deleteTodo(Long id) {
		todorepo.deleteById(id);
	}
	public Todo updateTodo(Long id,Todo todo) throws Exception {
		Todo existtodo = todorepo.findById(id).orElseThrow(()->new Exception());
		existtodo.setId(id);
		existtodo.setTask(todo.getTask());
		
		 return todorepo.save(existtodo);
		
	}
}
