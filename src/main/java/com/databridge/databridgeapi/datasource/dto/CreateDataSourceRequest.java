package com.databridge.databridgeapi.datasource.dto;

import com.databridge.databridgeapi.datasource.entity.DataSourceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateDataSourceRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 100,message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Source code is required")
    @Size(max=100,message = "Source code cannot exceed 50 characters")
    private String sourceCode;

    @NotNull(message = "Source type is required")
    private DataSourceType dataSourceType;

    @Size(max = 500,message = "Description cannot exceed 500 characters")
    private String description;

}
