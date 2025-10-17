package com.concentrix.hiringdata.repository;

import com.concentrix.hiringdata.entity.WorkdayData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkdayDataRepository extends JpaRepository<WorkdayData, String> {
}
