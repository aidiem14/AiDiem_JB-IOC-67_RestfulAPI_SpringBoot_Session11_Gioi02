package springboot.patientmanagement.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MedicalRecordResponse {
    private Long id;
    private String patientName;
    private String diagnosis;
    private boolean emergency;
    private LocalDateTime createdAt;
    private String message;
}
