package com.abbtech.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class RequestItemDto {

    private Long id;
    private String name;
    private BigDecimal price;
    private String image;
    private String description;
}