package com.Hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.Entity.PatientEntity;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Integer>{

}
