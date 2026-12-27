package com.databridge.databridgeapi.importjob.controller;

import com.databridge.databridgeapi.importjob.dto.CreateImportJobRequest;
import com.databridge.databridgeapi.importjob.dto.ImportJobResponse;
import com.databridge.databridgeapi.importjob.dto.UpdateImportJobRequest;
import com.databridge.databridgeapi.importjob.entity.ImportJob;
import com.databridge.databridgeapi.importjob.service.ImportJobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/import-jobs")
public class ImportJobController {
    private final ImportJobService importJobService;

    @PostMapping
    public ResponseEntity<ImportJobResponse> registerImportJob(@Valid @RequestBody CreateImportJobRequest request) {
        ImportJob savedImportJob = importJobService.registerImportJob(request);

        ImportJobResponse response = new ImportJobResponse();

        response.setId(savedImportJob.getId());
        response.setName(savedImportJob.getName());
        response.setJobCode(savedImportJob.getJobCode());
        response.setDescription(savedImportJob.getDescription());
        response.setActive(savedImportJob.isActive());
        response.setDataSourceId(savedImportJob.getDataSource().getId());
        response.setDataSourceName(savedImportJob.getDataSource().getName());
        response.setCreatedAt(savedImportJob.getCreatedAt());
        response.setUpdatedAt(savedImportJob.getUpdatedAt());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public List<ImportJobResponse> getAll() {
        return importJobService.getAllImportJobs();
    }

    @GetMapping("/{id}")
    public ImportJobResponse getById(@PathVariable Long id) {
        return importJobService.getImportJobResponseById(id);
    }

    @PutMapping("/{id}")
    public ImportJobResponse updateImportJob(@PathVariable Long id, @Valid @RequestBody UpdateImportJobRequest request){
        return importJobService.updateImportJob(id, request);
    }
}
