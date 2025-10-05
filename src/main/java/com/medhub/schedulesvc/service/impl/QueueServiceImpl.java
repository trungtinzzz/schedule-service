package com.medhub.schedulesvc.service.impl;

import com.medhub.schedulesvc.dto.QueueStatus;
import com.medhub.schedulesvc.dto.queue.QueueCreateDTO;
import com.medhub.schedulesvc.entity.QueueEntity;
import com.medhub.schedulesvc.repository.DoctorInfoRepository;
import com.medhub.schedulesvc.repository.FacultyInfoRepository;
import com.medhub.schedulesvc.repository.MedicalProfileRepository;
import com.medhub.schedulesvc.repository.QueueRepository;
import com.medhub.schedulesvc.service.QueueService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QueueServiceImpl implements QueueService {

  private final QueueRepository queueRepository;

  private final DoctorInfoRepository doctorInfoRepository;

  private final MedicalProfileRepository medicalProfileRepository;

  private final FacultyInfoRepository facultyInfoRepository;

  @Override
  public QueueEntity create(QueueCreateDTO createDTO) {
    var patient = medicalProfileRepository.findByEmail(createDTO.getPatientEmail())
        .orElseThrow(() -> new EntityNotFoundException("Not found patient profile with email: " + createDTO.getPatientEmail()));

    var faculty = facultyInfoRepository.findById(createDTO.getFacultyId())
        .orElseThrow(() -> new EntityNotFoundException("Not found faculty with id: " + createDTO.getFacultyId()));

    var queue = QueueEntity.builder()
        .number(1)
        .patient(patient)
        .faculty(faculty)
        .status(QueueStatus.QUEUED)
        .build();

    return queueRepository.save(queue);
  }

  @Override
  public QueueEntity cancelQueue(UUID patientId, UUID queueId) {
    var entity = queueRepository.findByIdAndPatientId(queueId, patientId)
        .orElseThrow(() -> new EntityNotFoundException("Queue not found with id: " + queueId));
    entity.setStatus(QueueStatus.CANCELED);
    return queueRepository.save(entity);
  }

  @Override
  public QueueEntity passQueue(UUID queueId) {
    var entity = queueRepository.findById(queueId).orElseThrow(() -> new EntityNotFoundException("Queue not found with id: " + queueId));
    entity.setStatus(QueueStatus.PASSED);
    return queueRepository.save(entity);
  }

  @Override
  public QueueEntity finishQueue(UUID doctorId, UUID queueId) {
    var entity = queueRepository.findById(queueId).orElseThrow(() -> new EntityNotFoundException("Queue not found with id: " + queueId));

    var doctorInfoEntity = doctorInfoRepository.findById(doctorId)
        .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));

    entity.setStatus(QueueStatus.FINISHED);
    entity.setDoctor(doctorInfoEntity);
    return queueRepository.save(entity);
  }

  public QueueEntity get(UUID id) {
    return queueRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Queue not found with id: " + id));
  }

  @Override
  public List<QueueEntity> getAll() {
    return queueRepository.findAll();
  }

  @Override
  public List<QueueEntity> getByFacultyId(Integer facultyId) {
    return queueRepository.findByFacultyId(facultyId);
  }

  @Override
  public List<QueueEntity> getByCurrentDoctorFaculty(UUID doctorId) {
    var doctor = doctorInfoRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));
    var facultyId = doctor.getFaculty().getId();

    return getByFacultyId(facultyId);
  }

  @Override
  public List<QueueEntity> getByPatientId(UUID patientId) {
    return queueRepository.findAllByPatientId(patientId);
  }

  @Override
  public void delete(UUID id) {
    if (!queueRepository.existsById(id)) {
      throw new EntityNotFoundException("Queue not found with id: " + id);
    }
    queueRepository.deleteById(id);
  }
}