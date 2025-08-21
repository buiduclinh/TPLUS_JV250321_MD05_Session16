package com.example.ra.Model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ServiceDTO {
    private String name;
    private Long totalService;
}