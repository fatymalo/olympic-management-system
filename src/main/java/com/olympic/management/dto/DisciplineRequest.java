package com.olympic.management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DisciplineRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    private String description;
}