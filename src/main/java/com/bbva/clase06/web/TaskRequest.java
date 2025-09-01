package com.bbva.clase06.web;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskRequest {
    
    @NotBlank(message = "El título de la tarea es obligatorio")
    private String title;
    
    private boolean completed = false;
}
