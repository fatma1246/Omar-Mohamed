package com.example.todo.controllers;

import com.example.todo.DTOs.ToDoresponseDto;
import com.example.todo.DTOs.TodoCreateDto;
import com.example.todo.DTOs.TodoUpdateDto;
import com.example.todo.Services.TodoService;
import com.example.todo.entities.Todo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/todo/")
@RequiredArgsConstructor
public class ToDocontroller {

    private final TodoService todoService;


    @PostMapping("createdto")
    public ResponseEntity<ToDoresponseDto> createTask(@RequestBody TodoCreateDto todoDto) {

        Todo createdTodo = todoService.createToDo(todoDto);
        ToDoresponseDto response = new ToDoresponseDto();
        response.setTitle(createdTodo.getTitle());
        response.setDescription(createdTodo.getDescription());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ToDoresponseDto>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTasks());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(
            @PathVariable Long id,
            @RequestBody TodoUpdateDto dto
    ) {
        Todo updatedTodo = todoService.updateTodo(id, dto);
        return ResponseEntity.ok(updatedTodo);
    }
    }

