package com.example.hospital_management.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.hospital_management.entities.Patient;
import com.example.hospital_management.entities.type.BloodGroupEnum;

public interface Patientrepository  extends  JpaRepository<Patient,Long>{
     Patient findByName(String name);
    Patient findByBirthdate(LocalDate birthdate);
    List<Patient> findByNameContainingOrderById(String query);
    
     @Query("Select p from Patient p where p.bloodGroup =?1") 
     List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupEnum bloodGroup);
    //  List<Patient> findByBirthdateOrEmail(LocalDate of, String string);
}