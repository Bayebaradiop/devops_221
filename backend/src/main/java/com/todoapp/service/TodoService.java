package com.todoapp.service;

import com.todoapp.model.TodoItem;
import com.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TodoService {

  private final TodoRepository todoRepository;

  public TodoService(TodoRepository todoRepository) {
    this.todoRepository = todoRepository;
  }

  public TodoItem save(TodoItem todoItem) {
    return todoRepository.save(todoItem);
  }

  public Optional<TodoItem> findById(Long id) {
    return todoRepository.findById(id);
  }

  public void deleteById(Long id) {
    todoRepository.deleteById(id);
  }
}
