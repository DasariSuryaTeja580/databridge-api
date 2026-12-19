package com.databridge.databridgeapi.datasource.dto;

import com.databridge.databridgeapi.datasource.entity.DataSourceType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

    @Getter
    @AllArgsConstructor
    public class DataSourceResponse {

        private Long id;
        private String name;
        private String sourceCode;
        private DataSourceType sourceType;
        private String description;
        private boolean active;
        private Instant createdAt;
        private Instant updatedAt;
    }

