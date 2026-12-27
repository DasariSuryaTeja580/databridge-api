package com.databridge.databridgeapi.importjob.entity;

import com.databridge.databridgeapi.datasource.entity.DataSource;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name="import_jobs")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class ImportJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(name="job_code", nullable = false, unique = true, length = 50)
    private String jobCode;
    @Column(length = 500)
    private String description;
    @Column(name = "is_active", nullable = false)
    private boolean active=true;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "data_source_id", nullable = false)
    private DataSource dataSource;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate(){
        Instant now=Instant.now();
        this.createdAt=now;
        this.updatedAt=now;
    }

    @PreUpdate
    protected void onUpdate(){
        this.updatedAt=Instant.now();
    }

    public ImportJob(
            String name,
            String jobCode,
            String description,
            boolean active,
            DataSource dataSource
    ) {
        this.name = name;
        this.jobCode = jobCode;
        this.description = description;
        this.active = active;
        this.dataSource = dataSource;
    }
    public void updateChanges(String name, String description, boolean active){
        this.name=name;
        this.description=description;
        this.active=active;
    }
}
