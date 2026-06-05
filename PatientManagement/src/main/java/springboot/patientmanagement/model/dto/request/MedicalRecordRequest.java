package springboot.patientmanagement.model.dto.request;

import lombok.Data;

@Data
public class MedicalRecordRequest {
    private String patientName;
    private String diagnosis;
    private boolean emergency;
}
