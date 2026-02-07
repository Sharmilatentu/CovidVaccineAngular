package com.capgemini.vaccine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini.vaccine.entity.Vaccine;
@Repository
public interface VaccineRepository extends JpaRepository<Vaccine, Integer>{
List<Vaccine> findByVaccineName(String vaccineName);
}
