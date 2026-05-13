package com.abbtech.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class RequestCategoryDto {
    private Long id;
    private String name;
    private String description;
    private String image;
}
