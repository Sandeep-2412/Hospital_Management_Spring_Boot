package com.example.hospitalmanagement.controllers;
import com.example.hospitalmanagement.models.Doctor;
import com.example.hospitalmanagement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;
    @GetMapping
    public List<Doctor> getDoctors() {
        System.out.println("Fetching all doctors");
        return doctorService.getDoctors();
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        System.out.println("Creating a new doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        System.out.println("Fetching a doctor by id");
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctorById(@PathVariable Long id) {
        System.out.println("Deleting a doctor by id");
        doctorService.deleteDoctorById(id);
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        System.out.println("Updating a doctor by id");
        doctorService.updateDoctor(id,doctor);
    }
}
