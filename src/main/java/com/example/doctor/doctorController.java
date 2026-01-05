package com.example.doctor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class doctorController {
    @GetMapping("/getAllDoctors")
    public String getAllDoctors(){
        return "All doctors";
    }

    @GetMapping("/getDoctor/{id}")
    public String getDoctorById(@PathVariable int id){
        return "doctor"+id;
    }
}