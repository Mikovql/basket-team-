package com.example.as4.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerDTO {

    private Long id;
    private String name;
    private int jersey;
    private String team;
    private int age;
}