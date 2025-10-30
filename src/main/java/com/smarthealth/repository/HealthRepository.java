package com.smarthealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarthealth.model.HealthData;
import java.util.List;

public interface HealthRepository extends JpaRepository<HealthData, Long> {
    List<HealthData> findTop10ByOrderByTimestampDesc();
}