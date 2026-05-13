package com.abbtech.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class RequestBrandItemDto {
    private String name;
    private String description;
    private String image;
    private Boolean active;
    private Boolean deleted;
    private List<RequestItemDto> items;

}


