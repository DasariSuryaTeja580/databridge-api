package com.databridge.databridgeapi.datasource.repository;

import com.databridge.databridgeapi.datasource.entity.DataSource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataSourceRepository extends JpaRepository<DataSource,Long> {
    boolean existsBySourceCode(String sourceCode);
}
