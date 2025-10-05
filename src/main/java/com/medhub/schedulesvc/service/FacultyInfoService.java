package com.medhub.schedulesvc.service;

import com.medhub.schedulesvc.dto.faculty.FacultyInfoCreateDTO;
import com.medhub.schedulesvc.dto.faculty.FacultyInfoUpdateDTO;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import com.medhub.schedulesvc.entity.FacultyInfoEntity;
import java.util.List;

public interface FacultyInfoService {

  FacultyInfoEntity create(FacultyInfoCreateDTO createDTO);

  FacultyInfoEntity get(Integer id);

  List<FacultyInfoEntity> getAll();

  FacultyInfoEntity update(Integer id, FacultyInfoUpdateDTO updateDTO);

  List<DoctorInfoEntity> getDoctorsInFaculty(Integer id);

  void delete(Integer id);
}
