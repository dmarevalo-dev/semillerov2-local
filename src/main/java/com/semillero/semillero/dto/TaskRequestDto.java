package com.semillero.semillero.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDto {

    @NotBlank(message = "El título de la tarea no puede estar vacío")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String taskTitle;
    
    @NotBlank(message = "La descripción de la tarea no puede estar vacía")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    private String taskDescription;
    
    @NotNull(message = "El idState no puede ser nulo")
    private Long idState;
    
    @NotNull(message = "El userId no puede ser nulo")
    private Long userId;    

}
