package com.smarthealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarthealth.model.Alert;
import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findTop10ByOrderByTimestampDesc();
}