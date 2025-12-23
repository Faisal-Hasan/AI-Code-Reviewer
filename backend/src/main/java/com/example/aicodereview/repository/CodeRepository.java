package com.example.aicodereview.repository;

import com.example.aicodereview.model.CodeSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CodeRepository extends JpaRepository<CodeSubmission, UUID> {
    // select * from tableName where userId='x'
    List<CodeSubmission> findByUserId(UUID userId);
}
