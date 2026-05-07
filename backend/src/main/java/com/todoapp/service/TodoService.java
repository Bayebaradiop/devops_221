package com.todoapp.service;

import com.todoapp.model.TodoItem;
import com.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

  private final TodoRepository todoRepository;

  public TodoService(TodoRepository todoRepository) {
    this.todoRepository = todoRepository;
  }

  public TodoItem save(TodoItem todoItem) {
    return todoRepository.save(todoItem);
  }
}
