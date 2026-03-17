package com.komal.jobtracker.repository;

import com.komal.jobtracker.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    long countByStatus(String status);

    List<Job> findAllByOrderByAppliedDateDesc();
}