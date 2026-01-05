package com.example.doctor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class DoctorController {

    private RestTemplate restTemplate;

    @Autowired
    public DoctorController(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    @GetMapping("/getAllDoctors")
    public String getAllDoctors(){
        return "All doctors";
    }

    @GetMapping("/getDoctor/{id}")
    public String getDoctorById(@PathVariable int id){
        return "doctor"+id;
    }

    @GetMapping("/getPatientFromDoctorService")
    public String getPatientFromDoctorService(){
        System.out.println("from getPatientFromDoctorService");
        String patientUrl = "http://patient-service:8080/api/getAllPatients";
        return restTemplate.getForObject(patientUrl, String.class);
    }

}