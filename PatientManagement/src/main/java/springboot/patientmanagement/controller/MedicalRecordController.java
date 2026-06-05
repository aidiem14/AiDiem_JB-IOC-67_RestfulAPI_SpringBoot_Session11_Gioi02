package springboot.patientmanagement.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.patientmanagement.model.dto.request.MedicalRecordRequest;
import springboot.patientmanagement.model.dto.response.MedicalRecordResponse;
import springboot.patientmanagement.service.MedicalRecordService;

@RestController
@RequestMapping("/api/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<MedicalRecordResponse> addRecord(@RequestBody MedicalRecordRequest request) {
        MedicalRecordResponse response = medicalRecordService.createRecord(request);
        return ResponseEntity.ok(response);
    }
}
