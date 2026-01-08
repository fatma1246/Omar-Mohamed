package com.example.todo.DTOs;

import lombok.Data;

@Data
public class TodoUpdateDto {
    private Long id;

    private String title;
    private String description;
}