package com.concentrix.hiringdata.repository;

import com.concentrix.hiringdata.entity.LineupData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LineupDataRepository extends JpaRepository<LineupData, String> {
}
