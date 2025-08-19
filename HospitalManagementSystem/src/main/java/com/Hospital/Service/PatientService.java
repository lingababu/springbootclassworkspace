package com.Hospital.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.Hospital.Entity.PatientEntity;
import com.Hospital.Repository.PatientRepository;

@Service
public class PatientService{

	@Autowired
	private PatientRepository patientRepository;

	public boolean save(PatientEntity patientEntity) {

		PatientEntity savedData = patientRepository.save(patientEntity);

		return savedData.getId() != null;

	}

	public List<PatientEntity> retriveData() {

		List<PatientEntity> patientList = patientRepository.findAll();

		return  patientList;	
	}


	public Optional<PatientEntity> getById(int id) {

		return patientRepository.findById(id);
	}

	public boolean updatePaitents(int id, PatientEntity pEntity) {

		Optional<PatientEntity> existingid =patientRepository.findById(id);

		if(existingid.isPresent()) {

			PatientEntity patientEntity = existingid.get();

			patientEntity.setName(pEntity.getName());
			patientEntity.setAge(pEntity.getAge());
			patientEntity.setDisease(pEntity.getDisease());
			patientEntity.setDoctorAssigned(pEntity.isDoctorAssigned());

			patientRepository.save(patientEntity);

			return true;
		}

		return false;
	}

	public boolean deleteById(int id) {

		if(getById(id).isPresent()) {

			patientRepository.deleteById(id);

			return true;
		}else {
			return false;
		}
	}
}
