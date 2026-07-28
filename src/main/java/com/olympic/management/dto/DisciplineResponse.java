package com.olympic.management.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DisciplineResponse {

    private Long id;
    private String name;
    private String description;
}