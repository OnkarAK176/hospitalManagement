package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.BloodType.BloodGroupType;
import com.example.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.hospitalManagement.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    Patient findByName(String name);

    List<Patient> findByBirthDate(LocalDate birthDate);//if we use string as data type here for date them it cause error as we have used LocalDate as a datatype while declaring this field

    List<Patient> findByBirthDateBetween(LocalDate birthDate1, LocalDate birthDate2);

    List<Patient> findByNameContaining(String name);
    List<Patient> findByNameStartingWith(String name);
    List<Patient> findByNameEndingWith(String name);
   // List<Patient> findByNameContainingOrderByNameDesc(String name);//gives result in descending order but by default it is in ascending order


    //All the above queries are the query methods which are already exists

    //To create our own queries we use @Query annotation
    @Query("SELECT p FROM Patient p WHERE p.bloodGroup =  ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate bornDate);

    @Query("SELECT new com.example.hospitalManagement.dto.BloodGroupCountResponseEntity(p.bloodGroup, COUNT(p)) " +
            "FROM Patient p GROUP BY p.bloodGroup")
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Query(value = "select * from patient", nativeQuery = true)//This is used to use raw sql query as it is
    List<Patient> findAllPatients();

    //Below query is using pagination which is similar to above one
    @Query(value = "select * from patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);


    @Transactional
    @Modifying//Tells JPQl about this query is about to update or modify content in database
    @Query("UPDATE Patient p SET name = :name Where p.id =:id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);
}
