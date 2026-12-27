package com.databridge.databridgeapi.importjob.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateImportJobRequest {
    @NotBlank(message = "Job name is required")
    @Size(max = 100, message = "Job name cannot exceed 100 characters")
    private String name;
    @NotBlank(message = "Job code is required")
    @Size(max = 50, message = "Job code cannot exceed 50 characters")
    private String jobCode;
    @Size(max=500, message = "Description cannot exceed 500 characters")
    private String description;
    @NotNull(message = "Data source ID is required")
    private Long dataSourceId;
    private Boolean active;
}
