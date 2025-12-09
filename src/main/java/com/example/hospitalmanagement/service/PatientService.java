package com.example.hospitalmanagement.service;
import com.example.hospitalmanagement.models.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    public Page<Patient> getAllPatients(int page, int size){
        try{
            System.out.println("Into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return patientRepository.findAll(pageable);
        }catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while fetching all patients {}",e.getMessage());
            return null;
        }
    }
    public Patient getPatientById(@RequestParam Long id){
        try{
            System.out.println("Into service layer");
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        }catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while fetching patient with Id {} {}",id,e.getMessage());
            return null;
        }
    }

    public Patient createPatient(@RequestBody Patient patient){
        try{
            patientRepository.save(patient);
            return patient;
        } catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while creating a patient {}",e.getMessage());
            return null;
        }
    }

    public void deletePatientById(@RequestParam Long id){
        try{
            logger.info("Deleting patient with ID {}",id);
            patientRepository.deleteById(id);
        } catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while deleting a patient with Id {} {}",id,e.getMessage());
        }
    }

    public Patient updatePatient(@RequestParam Long id, @RequestBody Patient updatedPatient){
        try{
            Optional<Patient> existingPatient =  patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patient p = existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);
                return updatedPatient;
            }
            else{
                logger.error("Patient with ID {} not found",id);
                return null;
            }
        } catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while updatuing a patient {}",e.getMessage());
            return null;
        }
    }
}
