package com.abc.demo.DoctorApp.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.abc.demo.DoctorApp.DTO.HospitalDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;


@Service
public class DoctorService {
	
	@Autowired
	DoctorRepository doctorRepo;
	@Autowired
	RestTemplate template;
//	@Autowired
//	WebClient webClent;
	
	
	
	public void createDoctor(DoctorEntity doctorDetails)
	{
	
		doctorRepo.save(doctorDetails);
	}
	

		
//		DoctorDTO dto = new DoctorDTO();
//		
//		dto.setDoctorId(doctorinfo.getDoctorId());
//		dto.setDoctorName(doctorinfo.getDoctorName());
//		dto.setDoctorAge(doctorinfo.getDoctorAge());
//		dto.setDoctorSpeciality(doctorinfo.getDoctorSpeciality());
//		
//		return dto;
		
		public ArrayList readParticularDoctor(int id) {
		    DoctorEntity doctorInfo=doctorRepo.findById(id).get();
		    int receivedHospitalID=doctorInfo.getHospitalId();
		    //RestTemplate template=new RestTemplate();
		   HospitalDTO hospitalDetails=template.getForEntity("http://HospitalApp/hospital/read/"+receivedHospitalID, HospitalDTO.class).getBody();
		    
		 //   HospitalDTO hospitalDetails=WebClient.create().get().uri("http://localhost:8080/hospital/read/"+receivedHospitalID).retrieve().bodyToMono(HospitalDTO.class).block();
		    ArrayList allDetails=new ArrayList();
		    allDetails.add(doctorInfo);
		    allDetails.add(hospitalDetails);
		    return allDetails;
		    
		}
	public List<DoctorEntity> readAllDoctors() {
	    return doctorRepo.findAll(); 
	}
	public void deleteParticularDoctor(int id) {
        doctorRepo.deleteById(id);
    }
	
}
