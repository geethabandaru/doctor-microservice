package com.abc.demo.DoctorApp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Service.DoctorService;

@RestController
@RequestMapping("/doctor")


public class DoctorController {
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public void recieveData(@RequestBody DoctorEntity doctorDetails)
	{		
		doctorService.createDoctor(doctorDetails);	
	}
	
	@GetMapping("/read")
    public List<DoctorEntity> getAllDoctors() {
        return doctorService.readAllDoctors();
    }

	@GetMapping("/read/{id}")
    public ArrayList getDoctorById(@PathVariable int id) {
        return doctorService.readParticularDoctor(id);
    }


    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteDoctor(@PathVariable int id) {
        doctorService.deleteParticularDoctor(id);
    }
	
	
	
	

}
