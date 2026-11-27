package com.sena.controllabs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.LoanEntity;

@Repository
public interface LoanRepository 
       extends JpaRepository<LoanEntity, Long> {
}