package springboot.patientmanagement.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import springboot.patientmanagement.model.dto.request.MedicalRecordRequest;
import springboot.patientmanagement.model.dto.response.MedicalRecordResponse;
import springboot.patientmanagement.model.entity.MedicalRecord;
import springboot.patientmanagement.repository.MedicalRecordRepository;
import springboot.patientmanagement.service.MedicalRecordService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecordResponse createRecord(MedicalRecordRequest request) {
        log.info("LỊCH SỬ Y TẾ: Bệnh nhân [{}] đã thực hiện khám lâm sàng.", request.getPatientName());

        if (request.isEmergency()) {
            log.warn("CẢNH BÁO: Bệnh nhân [{}] nhập viện trong tình trạng CẤP CỨU!", request.getPatientName());
        }

        MedicalRecord record = new MedicalRecord();
        record.setPatientName(request.getPatientName());
        record.setDiagnosis(request.getDiagnosis());
        record.setEmergency(request.isEmergency());
        record.setCreatedAt(LocalDateTime.now());

        MedicalRecord savedRecord = medicalRecordRepository.save(record);

        return new MedicalRecordResponse(
                savedRecord.getId(),
                savedRecord.getPatientName(),
                savedRecord.getDiagnosis(),
                savedRecord.isEmergency(),
                savedRecord.getCreatedAt(),
                "Đã ghi nhận lịch sử khám bệnh thành công!"
        );
    }
}
