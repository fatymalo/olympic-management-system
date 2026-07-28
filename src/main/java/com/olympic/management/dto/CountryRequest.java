package com.olympic.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CountryRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @NotBlank(message = "Le code est obligatoire")
    @Size(min = 3, max = 3, message = "Le code doit contenir exactement 3 caractères")
    private String code;

    @NotBlank(message = "Le continent est obligatoire")
    private String continent;
}