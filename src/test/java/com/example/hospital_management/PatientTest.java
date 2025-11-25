package com.example.hospital_management;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.hospital_management.entities.Patient;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatients() {
        List<Patient> plist = patientRepository.findAll();
        System.out.println(plist);
    }

    // @Test
    // public void testemail() {
    //     List<Patient> patientlist = patientRepository.findByBirthdateOrEmail(LocalDate.of(1988, 3, 15),
    //             "singh@gmail.com");
    //     List<Patient> a = patientRepository.findByNameContainingOrderById("ram");
    //     for (Patient p : patientlist) {
    //         System.out.println(p);
    //     }
    //     for (Patient o : a) {
    //         System.out.println(o);
    //     }
    //     List<Patient> blodgroupquery = patientRepository.findByBloodGroup(BloodGroupEnum.AB_Negative);
    //     for (Patient p : blodgroupquery) {
    //         System.out.println(p + "this is the bloodgroup . ");
    //     }

    // }
}

