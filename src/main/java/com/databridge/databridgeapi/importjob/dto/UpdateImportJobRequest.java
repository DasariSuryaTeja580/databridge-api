package com.databridge.databridgeapi.importjob.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateImportJobRequest {
    @NotBlank(message = "Job name is required")
    @Size(max = 100, message = "Job name cannot exceed 100 characters")
    private String name;
    @Size(max=500, message = "Description cannot exceed 500 characters")
    private String description;
    @NotNull(message = "Active status is required")
    private Boolean active;
}
