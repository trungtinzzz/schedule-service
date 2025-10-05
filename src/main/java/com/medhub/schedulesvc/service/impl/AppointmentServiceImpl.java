package com.medhub.schedulesvc.service.impl;

import com.medhub.schedulesvc.dto.AppointmentStatus;
import com.medhub.schedulesvc.dto.appointment.AppointmentCreateDTO;
import com.medhub.schedulesvc.entity.AppointmentEntity;
import com.medhub.schedulesvc.repository.AppointmentRepository;
import com.medhub.schedulesvc.repository.DoctorInfoRepository;
import com.medhub.schedulesvc.repository.FacultyInfoRepository;
import com.medhub.schedulesvc.repository.MedicalProfileRepository;
import com.medhub.schedulesvc.service.AppointmentService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

  private final AppointmentRepository appointmentRepository;
  private final DoctorInfoRepository doctorInfoRepository;
  private final FacultyInfoRepository facultyInfoRepository;
  private final MedicalProfileRepository medicalProfileRepository;

  @Override
  public AppointmentEntity create(AppointmentCreateDTO createDTO) {
    var faculty = facultyInfoRepository.findById(createDTO.getFacultyId()).orElseThrow(() -> new EntityNotFoundException("Faculty not found"));
    var patient = medicalProfileRepository.findById(createDTO.getPatientId()).orElseThrow(() -> new EntityNotFoundException("Patient not found"));

    var entity = AppointmentEntity.builder()
        .patient(patient)
        .faculty(faculty)
        .appointmentDate(createDTO.getAppointmentDate())
        .status(AppointmentStatus.BOOKED)
        .build();
    return appointmentRepository.save(entity);
  }

  @Override
  public AppointmentEntity get(UUID id) {
    return appointmentRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Appointment not found with id: " + id));
  }

  @Override
  public List<AppointmentEntity> getAppointmentsByPatient(UUID patientId) {
    return appointmentRepository.findAllByPatientId(patientId);
  }

  @Override
  public AppointmentEntity finishAppointment(UUID appointmentId, UUID doctorId) {
    var appointmentEntity = get(appointmentId);
    var doctorEntity = doctorInfoRepository.findById(doctorId)
        .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));

    appointmentEntity.setStatus(AppointmentStatus.FINISHED);
    appointmentEntity.setDoctor(doctorEntity);
    return appointmentRepository.save(appointmentEntity);
  }

  @Override
  public AppointmentEntity cancelAppointment(UUID appointmentId, UUID patientId) {
    var appointmentEntity = appointmentRepository.findAppointmentEntityByIdAndPatientId(appointmentId, patientId)
        .orElseThrow(() -> new EntityNotFoundException("Appointment not found with id: " + appointmentId));

    appointmentEntity.setStatus(AppointmentStatus.CANCELLED);
    return appointmentRepository.save(appointmentEntity);
  }

  @Override
  public List<AppointmentEntity> getAll() {
    return appointmentRepository.findAll();
  }

  @Override
  public List<AppointmentEntity> getByDoctorId(UUID doctorId) {
    return appointmentRepository.findAllByDoctorId(doctorId);
  }

  @Override
  public List<AppointmentEntity> getNotFinishedByFacultyId(Integer facultyId) {
    return appointmentRepository.findAllByFacultyId(facultyId);
  }

  @Override
  public List<AppointmentEntity> getByCurrentDoctorFaculty(UUID doctorId) {
    var doctor = doctorInfoRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));
    return getNotFinishedByFacultyId(doctor.getFaculty().getId());
  }

  @Override
  public void delete(UUID id) {
    if (!appointmentRepository.existsById(id)) {
      throw new EntityNotFoundException("Appointment not found with id: " + id);
    }
    appointmentRepository.deleteById(id);
  }
}