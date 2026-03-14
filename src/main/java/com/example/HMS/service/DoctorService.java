package com.example.HMS.service;


import com.example.HMS.models.Doctor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    public List<Doctor> getAllDoctors() {
        try {
            System.out.println("into service layer");
            return null;
        } catch (Exception e) {
            System.out.println("Error message:" + e.getMessage());
            logger.error("An error occured while fetching all doctors: {}", e.getMessage());
            return null;
        }
    }

    public Doctor getDoctorById(Long id) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message:" + e.getMessage());
            logger.error("An error occured while fetching doctor with Id {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Doctor createDoctor(Doctor doctor) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message:" + e.getMessage());
            logger.error(
                    "Error occurred while creating patient with details: {}",
                    doctor,
                    e
            );
            return null;
        }
    }

    public void deleteDoctor(Long id) {
        try {

        } catch (Exception e) {
            System.out.println("Error message:" + e.getMessage());
            logger.error("Error occurred while deleting patient with id {}", id, e);
        }
    }

    public Doctor updateDoctor(Long id) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message:" + e.getMessage());
            logger.error("Error occurred while updating patient with id {}", id, e);
            return null;
        }
    }
}


