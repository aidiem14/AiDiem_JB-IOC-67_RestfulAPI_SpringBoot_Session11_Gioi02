package springboot.patientmanagement.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import springboot.patientmanagement.model.dto.request.MedicalRecordRequest;
import springboot.patientmanagement.model.dto.request.PatientRequest;
import springboot.patientmanagement.model.dto.response.PatientResponse;
import springboot.patientmanagement.model.entity.Patient;
import springboot.patientmanagement.repository.PatientRepository;
import springboot.patientmanagement.service.PatientService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;

    @Override
    public PatientResponse addPatient(PatientRequest request) {

        if (request.getAge() > 120) {
            log.warn("CẢNH BÁO: Phát hiện thông tin tuổi bất thường! Bệnh nhân: {}, Tuổi: {}",
                    request.getName(), request.getAge());
        }

        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setAge(request.getAge());

        Patient savedPatient = patientRepository.save(patient);

        return new PatientResponse(
                savedPatient.getId(),
                savedPatient.getName(),
                savedPatient.getAge(),
                "Thêm bệnh nhân thành công!"
        );
    }

    @Override
    public List<Patient> searchStudentPatients() {
        log.trace("TẦNG SERVICE: Bắt đầu tiến hành tìm kiếm danh sách bệnh nhân là sinh viên.");

        List<Patient> students = patientRepository.findByOccupation("Sinh viên");

        log.trace("TẦNG SERVICE: Đã lấy dữ liệu từ Repository thành công. Số lượng tìm thấy: {}", students.size());
        return students;
    }

    @Override
    public void createRecord(MedicalRecordRequest request) {
        log.info("LỊCH SỬ Y TẾ: Bệnh nhân [{}] đã thực hiện khám lâm sàng vào lúc này.", request.getPatientName());

        if (request.isEmergency()) {
            log.warn("CẢNH BÁO: Bệnh nhân [{}] nhập viện trong tình trạng CẤP CỨU!", request.getPatientName());
        }
    }
}
