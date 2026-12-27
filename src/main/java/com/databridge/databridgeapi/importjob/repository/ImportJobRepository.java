package com.databridge.databridgeapi.importjob.repository;

import com.databridge.databridgeapi.importjob.entity.ImportJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
public interface ImportJobRepository extends JpaRepository<ImportJob, Long> {
    boolean existsByJobCode(String jobCode);
    List<ImportJob> findByDataSourceId(Long dataSourceId);
}
