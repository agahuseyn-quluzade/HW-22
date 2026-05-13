package com.abbtech.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class ResponseCategoryDto {
    private Long id;
    private String name;
    private String description;
}