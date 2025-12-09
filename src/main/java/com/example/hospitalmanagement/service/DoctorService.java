package com.example.hospitalmanagement.service;
import com.example.hospitalmanagement.models.Doctor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class DoctorService {

    private static final Logger logger =  LoggerFactory.getLogger(DoctorService.class);

    public List<Doctor> getDoctors(){
        try{
            System.out.println("Fetching Doctors");
            return null;
        } catch(Exception e){
            System.out.println("Error message "+e.getMessage());
            logger.error("An error occured while fetching Doctors {}",e.getMessage());
            return null;
        }
    }

    public Doctor createDoctor(@RequestBody Doctor doctor){
        try{
            System.out.println("Creating Doctor");
            return doctor;
        } catch(Exception e){
            System.out.println("Error message "+e.getMessage());
            logger.error("An error occured while creating Doctor {}",e.getMessage());
            return null;
        }
    }

    public Doctor getDoctorById(@RequestParam Long id){
        try{
            System.out.println("Fetching Doctor By ID");
            return null;
        } catch(Exception e){
            System.out.println("Error message "+e.getMessage());
            logger.error("An error occured while fetching Doctor by ID {} {}",id,e.getMessage());
            return null;
        }
    }

    public void deleteDoctorById(@RequestParam Long id){
        try{
            System.out.println("Deleting Doctor By ID");
        } catch(Exception e){
            System.out.println("Error message "+e.getMessage());
            logger.error("An error occured while deleting Doctor by ID {} {}",id,e.getMessage());
        }
    }

    public void updateDoctor(@RequestParam Long id, @RequestBody Doctor doctor){
        try{
            System.out.println("Updating Doctor By ID");
        } catch(Exception e){
            System.out.println("Error message "+e.getMessage());
            logger.error("An error occured while updating Doctor by ID {} {}",id,e.getMessage());
        }
    }
}
