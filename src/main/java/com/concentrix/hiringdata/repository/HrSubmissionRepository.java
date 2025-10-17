package com.concentrix.hiringdata.repository;

import com.concentrix.hiringdata.entity.HrSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSubmissionRepository extends JpaRepository<HrSubmission, Long> {
}
