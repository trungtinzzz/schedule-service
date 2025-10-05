package com.medhub.schedulesvc.service;

import com.medhub.schedulesvc.dto.doctor.DoctorInfoCreateDTO;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import java.util.List;
import java.util.UUID;

public interface DoctorInfoService {

  DoctorInfoEntity create(DoctorInfoCreateDTO createDTO);

  DoctorInfoEntity get(UUID doctorId);

  List<DoctorInfoEntity> getAll();

  DoctorInfoEntity addDoctorToFaculty(UUID doctorId, Integer facultyId);

  DoctorInfoEntity removeDoctorFromCurrentFaculty(UUID doctorId);

  void delete(UUID doctorId);
}