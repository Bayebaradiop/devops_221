package com.todoapp.controller;

import com.todoapp.model.TodoItem;
import com.todoapp.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

  private final TodoService todoService;

  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @GetMapping
  public List<TodoItem> getAll() {
    return todoService.findAll();
  }

  @PostMapping
  public TodoItem create(@RequestBody TodoItem todoItem) {
    return todoService.save(todoItem);
  }

  @PutMapping("/{id}")
  public ResponseEntity<TodoItem> update(@PathVariable Long id, @RequestBody TodoItem todoItem) {
    return todoService.findById(id)
      .map(existing -> {
        existing.setTitle(todoItem.getTitle());
        existing.setDescription(todoItem.getDescription());
        existing.setCompleted(todoItem.isCompleted());
        return ResponseEntity.ok(todoService.save(existing));
      })
      .orElseGet(() -> ResponseEntity.<TodoItem>notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (todoService.findById(id).isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    todoService.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
