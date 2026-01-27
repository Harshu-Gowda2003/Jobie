package com.jobie.repository;

import com.jobie.entity.JobSekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobSekerRepo extends JpaRepository<JobSekerProfile,Long> {

}
