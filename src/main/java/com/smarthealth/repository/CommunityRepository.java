package com.smarthealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarthealth.model.Community;

public interface CommunityRepository extends JpaRepository<Community, Long> {
    Community findByName(String name);
}
