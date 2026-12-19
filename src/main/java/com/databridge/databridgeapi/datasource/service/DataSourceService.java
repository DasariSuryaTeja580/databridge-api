package com.databridge.databridgeapi.datasource.service;

import com.databridge.databridgeapi.common.exception.DataSourceAlreadyExistsException;
import com.databridge.databridgeapi.common.exception.DataSourceNotFoundException;
import com.databridge.databridgeapi.datasource.dto.CreateDataSourceRequest;
import com.databridge.databridgeapi.datasource.dto.UpdateDataSourceRequest;
import com.databridge.databridgeapi.datasource.entity.DataSource;
import com.databridge.databridgeapi.datasource.repository.DataSourceRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DataSourceService {
    private final DataSourceRepository dataSourceRepository ;

    public DataSource registerDataSource(CreateDataSourceRequest request){

        if(dataSourceRepository.existsBySourceCode(request.getSourceCode())){
            throw new DataSourceAlreadyExistsException("Data source with this source code already exists");
        }

        DataSource dataSource=new DataSource(
                request.getName(),
                request.getSourceCode(),
                request.getDataSourceType(),
                request.getDescription()
        );
            return dataSourceRepository.save(dataSource);
    }

    public List<DataSource> getAllDataSources(){
        return dataSourceRepository.findAll();
    }

    public DataSource getDataSourceById(Long id){
        return dataSourceRepository.findById(id).orElseThrow(()->
                new DataSourceNotFoundException(
                        "Data source Not Found with Id:"+id
                ));
    }
    
    public DataSource updateDataSource(Long id, UpdateDataSourceRequest request){
        DataSource source=dataSourceRepository.findById(id).orElseThrow(()->new DataSourceNotFoundException(
                "Data source not found with id: " + id
        ));
        source.setName(request.getName());
        source.setDescription(request.getDescription());
        source.setActive(request.getActive());

        return dataSourceRepository.save(source);
    }

    public DataSource deactivateDataSource(Long id){
        DataSource source=dataSourceRepository.findById(id).orElseThrow(()->
                new DataSourceNotFoundException(" Data source not found with id: " + id)
        );
        source.setActive(false);

        return dataSourceRepository.save(source);
    }
}
