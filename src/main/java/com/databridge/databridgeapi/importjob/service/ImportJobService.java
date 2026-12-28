package com.databridge.databridgeapi.importjob.service;

import com.databridge.databridgeapi.common.exception.DataSourceInactiveException;
import com.databridge.databridgeapi.common.exception.DataSourceNotFoundException;
import com.databridge.databridgeapi.common.exception.ImportJobAlreadyExistsException;
import com.databridge.databridgeapi.common.exception.ImportJobNotFoundException;
import com.databridge.databridgeapi.datasource.entity.DataSource;
import com.databridge.databridgeapi.datasource.repository.DataSourceRepository;
import com.databridge.databridgeapi.importjob.dto.CreateImportJobRequest;
import com.databridge.databridgeapi.importjob.dto.ImportJobResponse;
import com.databridge.databridgeapi.importjob.dto.UpdateImportJobRequest;
import com.databridge.databridgeapi.importjob.entity.ImportJob;
import com.databridge.databridgeapi.importjob.repository.ImportJobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ImportJobService {
    private final ImportJobRepository importJobRepository;
    private final DataSourceRepository dataSourceRepository;

    public ImportJob registerImportJob(CreateImportJobRequest request){
        if(importJobRepository.existsByJobCode(request.getJobCode())){
            throw new ImportJobAlreadyExistsException(
                    "Import job by this code already exists");
        }
        DataSource dataSource=dataSourceRepository.findById(request.getDataSourceId()).
                orElseThrow(()->new DataSourceNotFoundException(
                        "Data source not found with id: " + request.getDataSourceId())
                );
        if(!dataSource.isActive()){
            throw new DataSourceInactiveException(
                    "Cannot create import job for an inactive source"
            );
        }
    boolean active= request.getActive()==null || request.getActive();

        ImportJob importJob=new ImportJob(
                request.getName(),
                request.getJobCode(),
                request.getDescription(),
                active,
                dataSource
                );

        return importJobRepository.save(importJob);
    }
    public List<ImportJobResponse> getAllImportJobs() {
        return importJobRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    private ImportJobResponse mapToResponse(ImportJob importJob) {
        ImportJobResponse response = new ImportJobResponse();

        response.setId(importJob.getId());
        response.setName(importJob.getName());
        response.setJobCode(importJob.getJobCode());
        response.setDescription(importJob.getDescription());
        response.setActive(importJob.isActive());
        response.setDataSourceId(importJob.getDataSource().getId());
        response.setDataSourceName(importJob.getDataSource().getName());
        response.setCreatedAt(importJob.getCreatedAt());
        response.setUpdatedAt(importJob.getUpdatedAt());

        return response;
    }

    public ImportJob getImportJobById(Long id){
        return importJobRepository.findById(id).orElseThrow(()->new ImportJobNotFoundException(
                "Import job not found with id : " +id));
    }

    public ImportJobResponse getImportJobResponseById(Long id) {

        ImportJob job = getImportJobById(id);

        ImportJobResponse response = new ImportJobResponse();

        response.setId(job.getId());
        response.setName(job.getName());
        response.setJobCode(job.getJobCode());
        response.setDescription(job.getDescription());
        response.setActive(job.isActive());
        response.setDataSourceId(job.getDataSource().getId());
        response.setDataSourceName(job.getDataSource().getName());
        response.setCreatedAt(job.getCreatedAt());
        response.setUpdatedAt(job.getUpdatedAt());

        return response;
    }

    public ImportJobResponse updateImportJob(Long id, UpdateImportJobRequest request){
        ImportJob job=importJobRepository.findById(id).orElseThrow(()->
                new ImportJobNotFoundException("Import job not found with id"+ id)
        );
        job.updateChanges(request.getName(),
                request.getDescription(),
                request.getActive());
        importJobRepository.flush();
        return mapToResponse(job);
    }
}

