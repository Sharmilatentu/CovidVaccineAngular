package com.capgemini.vaccine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini.vaccine.entity.Dose;
@Repository
public interface DoseRepository extends JpaRepository<Dose, Long> {
	//Dose findByUsername(String username);
	@Query(value = "select * from dose where user_id =:uid",nativeQuery = true)
List<Dose> searchingDoseByUserId(@Param("uid") long userId);
	

}
