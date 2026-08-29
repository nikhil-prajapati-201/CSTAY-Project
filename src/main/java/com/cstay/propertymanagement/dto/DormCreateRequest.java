package com.cstay.propertymanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DormCreateRequest {

    @NotBlank
    private String dormName;

    @NotBlank
    private String gender;

    @NotNull
    @Min(1)
    private Integer totalBeds;
}