package com.medhub.schedulesvc.repository;

import com.medhub.schedulesvc.entity.QueueEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QueueRepository extends JpaRepository<QueueEntity, UUID> {

  Optional<QueueEntity> findById(UUID id);

  Optional<QueueEntity> findByIdAndPatientId(UUID id, UUID patientId);

  @Query("SELECT q FROM QueueEntity q WHERE q.faculty.id = :facultyId")
  List<QueueEntity> findByFacultyId(@Param("facultyId") Integer facultyId);

  List<QueueEntity> findAllByPatientId(UUID patientId);
}