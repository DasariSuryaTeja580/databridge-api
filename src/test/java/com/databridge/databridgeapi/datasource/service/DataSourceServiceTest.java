
package com.databridge.databridgeapi.datasource.service;

import com.databridge.databridgeapi.common.exception.DataSourceAlreadyExistsException;
import com.databridge.databridgeapi.common.exception.DataSourceNotFoundException;
import com.databridge.databridgeapi.datasource.dto.CreateDataSourceRequest;
import com.databridge.databridgeapi.datasource.dto.UpdateDataSourceRequest;
import com.databridge.databridgeapi.datasource.entity.DataSource;
import com.databridge.databridgeapi.datasource.entity.DataSourceType;
import com.databridge.databridgeapi.datasource.repository.DataSourceRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DataSourceServiceTest {

    @Mock
    private DataSourceRepository dataSourceRepository;

    @InjectMocks
    private DataSourceService dataSourceService;


    // TEST 1: Should throw exception when source code already exists

    @Test
    void shouldThrowExceptionWhenDataSourceAlreadyExists() {

        // Arrange
        CreateDataSourceRequest request = new CreateDataSourceRequest();
        request.setName("HDFC Bank");
        request.setSourceCode("HDFC_BANK");
        request.setDataSourceType(DataSourceType.CSV);
        request.setDescription("HDFC bank statement");

        when(dataSourceRepository.existsBySourceCode("HDFC_BANK"))
                .thenReturn(true);

        // Act & Assert
        assertThrows(DataSourceAlreadyExistsException.class,
                () -> dataSourceService.registerDataSource(request));

        verify(dataSourceRepository).existsBySourceCode("HDFC_BANK");
        verify(dataSourceRepository, never()).save(any(DataSource.class));
    }


    // TEST 2: Should register a data source successfully

    @Test
    void shouldRegisterDataSourceSuccessfully() {

        // Arrange
        CreateDataSourceRequest request = new CreateDataSourceRequest();
        request.setName("HDFC Bank");
        request.setSourceCode("HDFC_BANK");
        request.setDataSourceType(DataSourceType.CSV);
        request.setDescription("HDFC bank statement");

        when(dataSourceRepository.existsBySourceCode("HDFC_BANK"))
                .thenReturn(false);

        when(dataSourceRepository.save(any(DataSource.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        DataSource result = dataSourceService.registerDataSource(request);

        // Assert
        assertNotNull(result);
        assertEquals("HDFC Bank", result.getName());
        assertEquals("HDFC_BANK", result.getSourceCode());
        assertEquals(DataSourceType.CSV, result.getSourceType());
        assertEquals("HDFC bank statement", result.getDescription());
        assertTrue(result.isActive());

        ArgumentCaptor<DataSource> captor =
                ArgumentCaptor.forClass(DataSource.class);

        verify(dataSourceRepository).save(captor.capture());

        DataSource savedDataSource = captor.getValue();

        assertEquals("HDFC_BANK", savedDataSource.getSourceCode());
        assertEquals("HDFC Bank", savedDataSource.getName());
    }


    // TEST 3: Should throw exception when data source ID does not exist

    @Test
    void shouldThrowExceptionWhenDataSourceNotFound() {

        // Arrange
        when(dataSourceRepository.findById(100L))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DataSourceNotFoundException.class,
                () -> dataSourceService.getDataSourceById(100L));

        verify(dataSourceRepository).findById(100L);
    }


    // TEST 4: Should return data source when ID exists

    @Test
    void shouldReturnDataSourceWhenIdExists() {

        // Arrange
        DataSource existingDataSource = new DataSource(
                "HDFC Bank",
                "HDFC_BANK",
                DataSourceType.CSV,
                "HDFC bank statement"
        );

        when(dataSourceRepository.findById(1L))
                .thenReturn(Optional.of(existingDataSource));

        // Act
        DataSource result = dataSourceService.getDataSourceById(1L);

        // Assert
        assertNotNull(result);
        assertSame(existingDataSource, result);

        verify(dataSourceRepository).findById(1L);
    }


    // TEST 5: Should deactivate a data source successfully

    @Test
    void shouldDeactivateDataSourceSuccessfully() {

        // Arrange
        DataSource existingDataSource = new DataSource(
                "HDFC Bank",
                "HDFC_BANK",
                DataSourceType.CSV,
                "HDFC bank statement"
        );

        when(dataSourceRepository.findById(1L))
                .thenReturn(Optional.of(existingDataSource));

        when(dataSourceRepository.save(existingDataSource))
                .thenReturn(existingDataSource);

        // Act
        DataSource result = dataSourceService.deactivateDataSource(1L);

        // Assert
        assertFalse(result.isActive());

        verify(dataSourceRepository).findById(1L);
        verify(dataSourceRepository).save(existingDataSource);
    }


    // TEST 6: Should update a data source successfully

    @Test
    void shouldUpdateDataSourceSuccessfully() {

        // Arrange
        DataSource existingDataSource = new DataSource(
                "HDFC Bank",
                "HDFC_BANK",
                DataSourceType.CSV,
                "Old description"
        );

        UpdateDataSourceRequest request = new UpdateDataSourceRequest();
        request.setName("HDFC Bank India");
        request.setDescription("Updated HDFC bank statement source");
        request.setActive(false);

        when(dataSourceRepository.findById(1L))
                .thenReturn(Optional.of(existingDataSource));

        when(dataSourceRepository.save(existingDataSource))
                .thenReturn(existingDataSource);

        // Act
        DataSource updatedDataSource =
                dataSourceService.updateDataSource(1L, request);

        // Assert
        assertEquals("HDFC Bank India", updatedDataSource.getName());
        assertEquals("Updated HDFC bank statement source",
                updatedDataSource.getDescription());
        assertFalse(updatedDataSource.isActive());

        verify(dataSourceRepository).findById(1L);
        verify(dataSourceRepository).save(existingDataSource);
    }


    // TEST 7: Should throw exception when updating a non-existing data source

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingDataSource() {

        // Arrange
        UpdateDataSourceRequest request = new UpdateDataSourceRequest();
        request.setName("HDFC Bank India");
        request.setDescription("Updated description");
        request.setActive(false);

        when(dataSourceRepository.findById(100L))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DataSourceNotFoundException.class,
                () -> dataSourceService.updateDataSource(100L, request));

        verify(dataSourceRepository).findById(100L);
        verify(dataSourceRepository, never()).save(any(DataSource.class));
    }


    // TEST 8: Should throw exception when deactivating a non-existing data source

    @Test
    void shouldThrowExceptionWhenDeactivatingNonExistingDataSource() {

        // Arrange
        when(dataSourceRepository.findById(100L))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DataSourceNotFoundException.class,
                () -> dataSourceService.deactivateDataSource(100L));

        verify(dataSourceRepository).findById(100L);
        verify(dataSourceRepository, never()).save(any(DataSource.class));
    }


    // TEST 9: Should return all data sources

    @Test
    void shouldReturnAllDataSources() {

        // Arrange
        DataSource source1 = new DataSource(
                "HDFC Bank",
                "HDFC_BANK",
                DataSourceType.CSV,
                "HDFC statement"
        );

        DataSource source2 = new DataSource(
                "ICICI Bank",
                "ICICI_BANK",
                DataSourceType.CSV,
                "ICICI statement"
        );

        List<DataSource> expectedSources = List.of(source1, source2);

        when(dataSourceRepository.findAll())
                .thenReturn(expectedSources);

        // Act
        List<DataSource> actualSources =
                dataSourceService.getAllDataSources();

        // Assert
        assertEquals(2, actualSources.size());
        assertSame(source1, actualSources.get(0));
        assertSame(source2, actualSources.get(1));

        verify(dataSourceRepository).findAll();
    }
}
