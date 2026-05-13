package com.abbtech.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class RequestBrandDto {

    private Long id;
    private String name;
    private String description;
    private String image;
    private Boolean isActive;
    private Boolean isDeleted;

}