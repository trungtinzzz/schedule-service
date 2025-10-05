package com.medhub.schedulesvc.service;

import com.medhub.schedulesvc.dto.queue.QueueCreateDTO;
import com.medhub.schedulesvc.entity.QueueEntity;
import java.util.List;
import java.util.UUID;

public interface QueueService {

  QueueEntity create(QueueCreateDTO createDTO);

  QueueEntity cancelQueue(UUID patientId, UUID queueId);

  QueueEntity passQueue(UUID queueId);

  QueueEntity finishQueue(UUID doctorId, UUID queueId);

  List<QueueEntity> getAll();

  List<QueueEntity> getByFacultyId(Integer facultyId);

  List<QueueEntity> getByCurrentDoctorFaculty(UUID doctorId);

  List<QueueEntity> getByPatientId(UUID patientId);

  void delete(UUID id);
}