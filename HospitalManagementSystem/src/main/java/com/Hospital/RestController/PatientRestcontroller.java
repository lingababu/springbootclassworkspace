package com.Hospital.RestController;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Hospital.Entity.PatientEntity;
import com.Hospital.Service.PatientService;

@RestController
public class PatientRestcontroller {

	@Autowired
	private PatientService patientService;

	@PostMapping("/saveData")
	public ResponseEntity<String> save(@RequestBody PatientEntity patientEntity){

		boolean status = patientService.save(patientEntity);

		if(status) {
			return ResponseEntity.ok("Patient data saved successfully");
		}

		return ResponseEntity.badRequest().body("Error occured, Data not saved");	
	}

	@GetMapping("/getPatientsData")
	public ResponseEntity<?> getPatientsData(){

		List<PatientEntity> patients =  patientService.retriveData();

		if(patients.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Patient Data Found.");
		}

		return ResponseEntity.ok(patients);
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable int id){

		Optional<PatientEntity> IdData =  patientService.getById(id);

		if(IdData.isPresent()) {

			return ResponseEntity.ok(IdData);
		}else {

			return ResponseEntity.badRequest().body("Invalid ID: "+ id);

		}
	}

	@PostMapping("/updateBy/{id}")
	public ResponseEntity<?> updatePatientDetails(@PathVariable int id, @RequestBody PatientEntity patientEntity){

		boolean status = patientService.updatePaitents(id, patientEntity);

		if(status) {

			return ResponseEntity.ok("Details updated for patient id: "+ id);
		}else

			return ResponseEntity.badRequest().body("Invalid patient id: "+ id);	
	}

	@DeleteMapping("/deleteBy/{id}")
	public ResponseEntity<?> deleteById(@PathVariable int id){
		
		boolean IdPresentCheck = patientService.deleteById(id);
		
		if(IdPresentCheck) {
			
			return ResponseEntity.ok("Patient Details has been deleted, ID: "+ id);
		}

		return ResponseEntity.badRequest().body("Invalid ID: "+id);
	}
}
