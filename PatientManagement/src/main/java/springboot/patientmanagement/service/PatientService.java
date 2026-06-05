package springboot.patientmanagement.service;

import springboot.patientmanagement.model.dto.request.MedicalRecordRequest;
import springboot.patientmanagement.model.dto.request.PatientRequest;
import springboot.patientmanagement.model.dto.response.PatientResponse;
import springboot.patientmanagement.model.entity.Patient;

import java.util.List;

public interface PatientService {
    PatientResponse addPatient(PatientRequest request);
    List<Patient> searchStudentPatients();
    void createRecord(MedicalRecordRequest request);
}
