package com.example.HMS.controllers;

import com.example.HMS.models.Patient;
import com.example.HMS.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/patients")
public class PatientController  {

    @Autowired
    private PatientService patientService;



    @GetMapping
    public Page<Patient> getAllPatients(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "2") int size){
      System.out.println("Fetching the patients");
      return patientService.getAllPatients(page, size);}

      @PostMapping
        public  Patient createPatient(@RequestBody Patient patient)
      {
          System.out.println("Creating patient");
          return patientService.createPatient(patient);
        }

        @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        System.out.println("Fetching id by ID");
        return patientService.getPatientById(id);

        }

        @DeleteMapping("/{id}")
        public void deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);

    }

    @PutMapping("/{id}")
    public void updatePatient(@PathVariable Long id,@RequestBody Patient patient){
        patientService.updatePatient(id,patient);

    }
}


