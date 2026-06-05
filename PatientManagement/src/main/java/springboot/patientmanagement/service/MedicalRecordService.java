package springboot.patientmanagement.service;

import springboot.patientmanagement.model.dto.request.MedicalRecordRequest;
import springboot.patientmanagement.model.dto.response.MedicalRecordResponse;

public interface MedicalRecordService {
    MedicalRecordResponse createRecord(MedicalRecordRequest request);
}
