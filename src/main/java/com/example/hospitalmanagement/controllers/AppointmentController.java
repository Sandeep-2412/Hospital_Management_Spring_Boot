package com.example.hospitalmanagement.controllers;
import com.example.hospitalmanagement.models.Appointment;
import com.example.hospitalmanagement.service.AppointmentService;
import com.example.hospitalmanagement.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {


    private final AppointmentService appointmentService;
    private final WebhookService webhookService;
    @Autowired
    public AppointmentController(AppointmentService appointmentService, WebhookService webhookService) {
        this.appointmentService = appointmentService;
        this.webhookService = webhookService;
    }

    @GetMapping
    public List<Appointment> getAppointments() {
        System.out.println("Fetching all appointments");
        return appointmentService.getAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating a new appointment");
        Appointment appointment1 = appointmentService.createAppointment(appointment);
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentID", appointment1.getId());
        payload.put("patientID", appointment1.getPatientId());
        payload.put("doctorID", appointment1.getDoctorId());
        payload.put("date", appointment1.getDate());
        String WebhookURL = "http://localhost/8081/webhook";
        webhookService.sendWebhook(WebhookURL, payload);
        return appointment1;
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("Fetching an appointment by id");
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointmentById(@PathVariable Long id) {
        System.out.println("Deleting an appointment by id");
        appointmentService.deleteAppointmentById(id);
    }

    @PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        System.out.println("Updating an appointment by id");
        appointmentService.updateAppointment(id, appointment);
    }
}
