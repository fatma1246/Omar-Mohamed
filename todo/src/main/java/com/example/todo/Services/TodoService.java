package com.example.todo.Services;

import com.example.todo.DTOs.ToDoresponseDto;
import com.example.todo.DTOs.TodoCreateDto;
import com.example.todo.DTOs.TodoUpdateDto;
import com.example.todo.config.UserPrincipal;
import com.example.todo.entities.Todo;
import com.example.todo.entities.User;
import com.example.todo.enums.TodoStatus;
import com.example.todo.repositories.TodoRepository;
import com.example.todo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    // Helper method for authorization lookup (avoids passing user ID everywhere)
    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated.");
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserPrincipal userPrincipal) {
            return userRepository.findById(userPrincipal.getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Authenticated user not found in database."));
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot determine authenticated user identity.");
        }
    }


    public Todo createToDo(TodoCreateDto dto) {
        User user = getAuthenticatedUser();

        Todo newTodo = new Todo();
        newTodo.setTitle(dto.getTitle());
        newTodo.setDescription(dto.getDescription());
        newTodo.setStatus(TodoStatus.NOTDone);
        newTodo.setUser(user);
        return todoRepository.save(newTodo);
    }

    public List<ToDoresponseDto> getAllTasks() {
        User user = getAuthenticatedUser();
        return todoRepository.findByUser(user)
                .stream()
                .map(task -> {
                    ToDoresponseDto dto = new ToDoresponseDto();
                    dto.setTitle(task.getTitle());
                    dto.setId(task.getId());
                    dto.setDescription(task.getDescription());
                    return dto;
                })
                .toList();
    }

    public void delete(Long taskId) {
        User user = getAuthenticatedUser();

        Todo todo = todoRepository.findByIdAndUser(taskId, user)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Todo not found or you do not have permission"));

        todoRepository.delete(todo);
    }

    public Todo updateTodo(Long todoId, TodoUpdateDto dto) {
        User user = getAuthenticatedUser();

        Todo todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Todo not found"));

        if (!todo.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "You are not allowed to update this todo");
        }

        // Update fields (only if provided)
        if (dto.getTitle() != null) {
            todo.setTitle(dto.getTitle());
        }

        if (dto.getDescription() != null) {
            todo.setDescription(dto.getDescription());
        }



        return todoRepository.save(todo);
    }
}