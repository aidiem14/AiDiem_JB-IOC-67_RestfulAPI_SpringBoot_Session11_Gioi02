package springboot.patientmanagement.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.patientmanagement.model.dto.request.PatientRequest;
import springboot.patientmanagement.model.dto.response.PatientResponse;
import springboot.patientmanagement.model.entity.Patient;
import springboot.patientmanagement.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Slf4j

public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponse> addPatient(@RequestBody PatientRequest request) {
        log.info("Hệ thống nhận yêu cầu thêm mới bệnh nhân. Tên: {}", request.getName());

        PatientResponse response = patientService.addPatient(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Patient>> getStudentPatients() {
        List<Patient> studentPatients = patientService.searchStudentPatients();
        return ResponseEntity.ok(studentPatients);
    }

    @GetMapping("/test-error")
    public void triggerError() {
        int calculateError = 10 / 0;
    }
}