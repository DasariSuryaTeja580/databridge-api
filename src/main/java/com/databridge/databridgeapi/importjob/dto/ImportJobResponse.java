package com.databridge.databridgeapi.importjob.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ImportJobResponse {
    private Long id;
    private String name;
    private String jobCode;
    private String description;
    private boolean active;
    private Long dataSourceId;
    private String dataSourceName;
    private Instant createdAt;
    private Instant updatedAt;
}
