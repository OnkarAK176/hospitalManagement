package com.example.hospitalManagement;


import com.example.hospitalManagement.BloodType.BloodGroupType;
import com.example.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.repository.PatientRepository;
import com.example.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patients = patientRepository.findAll();
        System.out.println(patients);
    }

    @Test
    public void testTransactionsMethod() {
//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(2006,7,7));
//        List<Patient> patients = patientRepository.findAllPatients();
//        for(Patient p:patients){
//            System.out.println(p);
//        }
        //Above code returns list but below one returns page


        Page<Patient> patients = patientRepository.findAllPatients(PageRequest.of(0, 2));
        for(Patient p:patients){
            System.out.println(p);
        }



//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(Object[] bloodGroup:bloodGroupList){
//            System.out.println(bloodGroup[0]+" "+bloodGroup[1]);
//        }

//         List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//         for(BloodGroupCountResponseEntity bloodGroup : bloodGroupList){
//             System.out.println(bloodGroup );
//         }


//        int rowsUpdated = patientRepository.updateNameWithId("Yashraj Karande", 3L);
//        System.out.println(rowsUpdated);
    }

}
