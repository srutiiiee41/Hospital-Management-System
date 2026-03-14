package com.example.HMS.controllers;

import com.example.HMS.models.Appointment;
import com.example.HMS.service.AppointmentService;
import com.example.HMS.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private WebhookService webhookService;


    @GetMapping
    public List<Appointment> getAllAppointments() {
        System.out.println("Fetching the appointments");
        return appointmentService.getAllAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointmentRequest) {
        System.out.println("Creating appointment");
        Appointment appointment = appointmentService.createAppointment(appointmentRequest);
        //prepare webhook payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId",appointment.getId());
        payload.put("patientId",appointment.getPatientId());
        payload.put("doctorId",appointment.getDoctorId());
        payload.put("appointmentDate",appointment.getDate());
        //send webhook
        String webhookUrl = "http://localhost:8081/webhook";
        webhookService.sendWebhook(webhookUrl,payload);



        return appointment;
    }

//    @GetMapping("/{id}")
//    public Appointment getAppointmentById(@PathVariable Long id) {
//        System.out.println("Fetching appointment by ID");
//        return appointmentService.getAppointmentById(id);
//    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id,
                                         @RequestBody Appointment appointment) {
        System.out.println("Updating appointment with ID: " + id);
        return appointmentService.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        System.out.println("Deleting appointment with ID: " + id);
        appointmentService.deleteAppointment(id);
    }

}
