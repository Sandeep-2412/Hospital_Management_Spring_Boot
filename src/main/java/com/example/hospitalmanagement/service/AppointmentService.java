package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.models.Appointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    public List<Appointment> getAppointments() {
        try{
            System.out.println("Into service layer");
            return null;
        } catch(Exception e){
            System.out.println("Exception in service layer");
            logger.error("An error occured while retrieving an appointment {}",e.getMessage());
            return null;
        }
    }

    public Appointment createAppointment(@RequestBody Appointment appointment) {
        try{
            System.out.println("Creating a new appointment");
            return null;
        } catch(Exception e){
            System.out.println("Exception in service layer");
            logger.error("An error occured while creating a new appointment {}",e.getMessage());
            return null;
        }
    }

    public Appointment getAppointmentById(@RequestParam Long id){
        try{
            System.out.println("Into service layer");
            return null;
        }  catch(Exception e){
            System.out.println("Exception in service layer");
            logger.error("An error occured while retrieving an appointment with ID {} {}",id,e.getMessage());
            return null;
        }
    }

    public void deleteAppointmentById(@RequestParam Long id){
        try{
        } catch (Exception e) {
            System.out.println("Exception in service layer");
            logger.error("An error occured while deleting an appointment by ID {} {}",id,e.getMessage());
        }
    }

    public void updateAppointment(@RequestParam Long id, @RequestBody Appointment appointment){
        try{

        } catch(Exception e){
            System.out.println("Exception in service layer");
            logger.error("An error occured while updating an appointment with ID {} {}",id,e.getMessage());
        }
    }
}
