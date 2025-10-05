package com.medhub.schedulesvc.repository;

import com.medhub.schedulesvc.entity.AppointmentEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, UUID> {

  Optional<AppointmentEntity> findAppointmentEntityByIdAndPatientId(UUID id, UUID patientId);

  @Query("SELECT a FROM AppointmentEntity a WHERE a.faculty.id = :facultyId")
  List<AppointmentEntity> findAllByFacultyId(@Param("facultyId") Integer facultyId);

  @Query("SELECT a FROM AppointmentEntity a WHERE a.doctor.id = :doctorId")
  List<AppointmentEntity> findAllByDoctorId(@Param("doctorId") UUID doctorId);

  List<AppointmentEntity> findAllByPatientId(UUID patientId);
}