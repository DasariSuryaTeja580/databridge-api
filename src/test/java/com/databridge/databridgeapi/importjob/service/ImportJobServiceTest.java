package com.databridge.databridgeapi.importjob.service;

import com.databridge.databridgeapi.common.exception.DataSourceInactiveException;
import com.databridge.databridgeapi.common.exception.DataSourceNotFoundException;
import com.databridge.databridgeapi.common.exception.ImportJobAlreadyExistsException;
import com.databridge.databridgeapi.datasource.entity.DataSource;
import com.databridge.databridgeapi.datasource.entity.DataSourceType;
import com.databridge.databridgeapi.datasource.repository.DataSourceRepository;
import com.databridge.databridgeapi.importjob.dto.CreateImportJobRequest;
import com.databridge.databridgeapi.importjob.entity.ImportJob;
import com.databridge.databridgeapi.importjob.repository.ImportJobRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ImportJobServiceTest {
    @Mock
    private ImportJobRepository importJobRepository;

    @Mock
    private DataSourceRepository dataSourceRepository;

    @InjectMocks
    private ImportJobService importJobService;

    @Test
    void testRegisterImportJob() {
        DataSource dataSource = new DataSource("HDFC Bank",
                "HDFC_BANK",
                DataSourceType.CSV,
                "HDFC bank statement");

        when(importJobRepository.existsByJobCode("CUSTOMER_IMPORT_001")).thenReturn(false);

        when(dataSourceRepository.findById(1L)).thenReturn(Optional.of(dataSource));

        when(importJobRepository.save(any(ImportJob.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        CreateImportJobRequest request = new CreateImportJobRequest();

        request.setName("Customer Data Import");
        request.setJobCode("CUSTOMER_IMPORT_001");
        request.setDescription("Import customer records");
        request.setDataSourceId(1L);
        request.setActive(true);

        ImportJob result = importJobService.registerImportJob(request);

        assertNotNull(result);
        assertEquals("Customer Data Import",result.getName());
        assertEquals("CUSTOMER_IMPORT_001", result.getJobCode());
        assertEquals("Import customer records", result.getDescription());
        assertTrue(result.isActive());
        assertSame(dataSource,result.getDataSource());

        verify(importJobRepository).existsByJobCode("CUSTOMER_IMPORT_001");
        verify(dataSourceRepository).findById(1L);
        verify(importJobRepository).save(any(ImportJob.class));

    }
    @Test
    void shouldThrowExceptionWhenImportJobAlreadyExists(){
        CreateImportJobRequest request=new CreateImportJobRequest();

        request.setName("Customer Data Import");
        request.setJobCode("CUSTOMER_IMPORT_001");
        request.setDescription("Import customer records");
        request.setDataSourceId(1L);
        request.setActive(true);

        when(importJobRepository.existsByJobCode("CUSTOMER_IMPORT_001"))
                .thenReturn(true);

        assertThrows(ImportJobAlreadyExistsException.class,()->importJobService.registerImportJob(request));

        verify(importJobRepository).existsByJobCode("CUSTOMER_IMPORT_001");

        verify(dataSourceRepository, never()).findById(anyLong());

        verify(importJobRepository, never()).save(any(ImportJob.class));
    }

    @Test
    void shouldThrowExceptionWhenDataSourceNotFound(){
        CreateImportJobRequest request = new CreateImportJobRequest();
        request.setName("Customer Data Import");
        request.setJobCode("CUSTOMER_IMPORT_002");
        request.setDescription("Import customer records");
        request.setDataSourceId(100L);
        request.setActive(true);

        when(importJobRepository.existsByJobCode("CUSTOMER_IMPORT_002")).thenReturn(false);

        when(dataSourceRepository.findById(100L)).thenReturn(Optional.empty());

        assertThrows(DataSourceNotFoundException.class,
                ()->importJobService.registerImportJob(request));

        verify(importJobRepository).existsByJobCode("CUSTOMER_IMPORT_002");
        verify(dataSourceRepository).findById(100L);

        verify(importJobRepository, never()).save(any(ImportJob.class));
    }

    @Test
    void shouldThrowExceptionWhenDataSourceIsInactive(){
        CreateImportJobRequest request = new CreateImportJobRequest();
        request.setName("Customer Data Import");
        request.setJobCode("CUSTOMER_IMPORT_003");
        request.setDescription("Import customer records");
        request.setDataSourceId(1L);
        request.setActive(true);

        DataSource dataSource=mock(DataSource.class);

        when(importJobRepository.existsByJobCode("CUSTOMER_IMPORT_003")).thenReturn(false);

        when(dataSourceRepository.findById(1L)).thenReturn(Optional.of(dataSource));

        assertThrows(DataSourceInactiveException.class,
                () -> importJobService.registerImportJob(request));

        verify(importJobRepository).existsByJobCode("CUSTOMER_IMPORT_003");
        verify(dataSourceRepository).findById(1L);
        verify(importJobRepository,  never()).save(any(ImportJob.class));
    }

}
