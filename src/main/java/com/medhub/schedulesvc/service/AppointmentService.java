package com.medhub.schedulesvc.service;

import com.medhub.schedulesvc.dto.appointment.AppointmentCreateDTO;
import com.medhub.schedulesvc.entity.AppointmentEntity;
import java.util.List;
import java.util.UUID;

public interface AppointmentService {

  AppointmentEntity create(AppointmentCreateDTO createDTO);

  AppointmentEntity get(UUID appointmentId);

  List<AppointmentEntity> getAppointmentsByPatient(UUID patientId);

  AppointmentEntity finishAppointment(UUID appointmentId, UUID doctorId);

  AppointmentEntity cancelAppointment(UUID appointmentId, UUID patientId);

  List<AppointmentEntity> getAll();

  List<AppointmentEntity> getByDoctorId(UUID doctorId);


  List<AppointmentEntity> getNotFinishedByFacultyId(Integer facultyId);

  List<AppointmentEntity> getByCurrentDoctorFaculty(UUID doctorId);

  void delete(UUID id);
}
