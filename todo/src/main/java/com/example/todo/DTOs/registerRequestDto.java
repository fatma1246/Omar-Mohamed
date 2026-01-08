package com.example.todo.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class registerRequestDto {
    private String email;
    private String password ;
    private String name ;


}
