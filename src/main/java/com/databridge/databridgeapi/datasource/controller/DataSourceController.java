package com.databridge.databridgeapi.datasource.controller;

import com.databridge.databridgeapi.datasource.dto.CreateDataSourceRequest;
import com.databridge.databridgeapi.datasource.dto.DataSourceResponse;
import com.databridge.databridgeapi.datasource.dto.UpdateDataSourceRequest;
import com.databridge.databridgeapi.datasource.entity.DataSource;
import com.databridge.databridgeapi.datasource.service.DataSourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/data-sources")
@RequiredArgsConstructor
public class DataSourceController {
    private final DataSourceService dataSourceService;
    @PostMapping
    public ResponseEntity<DataSourceResponse> createDataSource
            (@Valid @RequestBody CreateDataSourceRequest request){
        DataSource savedDataSource=dataSourceService.registerDataSource(request);

        DataSourceResponse response=new DataSourceResponse(
                savedDataSource.getId(),
                savedDataSource.getName(),
                savedDataSource.getSourceCode(),
                savedDataSource.getSourceType(),
                savedDataSource.getDescription(),
                savedDataSource.isActive(),
                savedDataSource.getCreatedAt(),
                savedDataSource.getUpdatedAt()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping()
    public ResponseEntity<List<DataSourceResponse>> getAllDataSources(){
        List<DataSource> dataSources=dataSourceService.getAllDataSources();

        List<DataSourceResponse> responses=new ArrayList<>();

        for(DataSource source:dataSources){
            responses.add(new DataSourceResponse(
                    source.getId(),
                    source.getName(),
                    source.getSourceCode(),
                    source.getSourceType(),
                    source.getDescription(),
                    source.isActive(),
                    source.getCreatedAt(),
                    source.getUpdatedAt()
            ));
        }
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataSourceResponse> getDataSourceById(@PathVariable Long id){
        DataSource source=dataSourceService.getDataSourceById(id);

        DataSourceResponse response = new DataSourceResponse(
                source.getId(),
                source.getName(),
                source.getSourceCode(),
                source.getSourceType(),
                source.getDescription(),
                source.isActive(),
                source.getCreatedAt(),
                source.getUpdatedAt()
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DataSourceResponse> UpdateDataSource
            (@PathVariable Long id,
             @Valid @RequestBody UpdateDataSourceRequest request){
        DataSource updatedSource=dataSourceService.updateDataSource(id,request);

        DataSourceResponse response=new DataSourceResponse(
                updatedSource.getId(),
                updatedSource.getName(),
                updatedSource.getSourceCode(),
                updatedSource.getSourceType(),
                updatedSource.getDescription(),
                updatedSource.isActive(),
                updatedSource.getCreatedAt(),
                updatedSource.getUpdatedAt()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<DataSourceResponse> deactivateDataSource(@PathVariable Long id){
        DataSource source=dataSourceService.deactivateDataSource(id);

        DataSourceResponse response=new DataSourceResponse(
                source.getId(),
                source.getName(),
                source.getSourceCode(),
                source.getSourceType(),
                source.getDescription(),
                source.isActive(),
                source.getCreatedAt(),
                source.getUpdatedAt()
        );

        return ResponseEntity.ok(response);
    }
}
