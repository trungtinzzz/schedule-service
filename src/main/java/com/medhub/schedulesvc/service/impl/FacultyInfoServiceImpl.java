package com.medhub.schedulesvc.service.impl;

import com.medhub.schedulesvc.dto.faculty.FacultyInfoCreateDTO;
import com.medhub.schedulesvc.dto.faculty.FacultyInfoUpdateDTO;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import com.medhub.schedulesvc.entity.FacultyInfoEntity;
import com.medhub.schedulesvc.repository.DoctorInfoRepository;
import com.medhub.schedulesvc.repository.FacultyInfoRepository;
import com.medhub.schedulesvc.service.FacultyInfoService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FacultyInfoServiceImpl implements FacultyInfoService {

  private final FacultyInfoRepository facultyInfoRepository;

  private final DoctorInfoRepository doctorInfoRepository;

  @Override
  public FacultyInfoEntity create(FacultyInfoCreateDTO createDTO) {
    var entity = FacultyInfoEntity.builder()
        .name(createDTO.getName())
        .description(createDTO.getDescription())
        .build();
    return facultyInfoRepository.save(entity);
  }

  @Override
  public FacultyInfoEntity get(Integer id) {
    return facultyInfoRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Faculty not found with id: " + id));
  }

  @Override
  public List<FacultyInfoEntity> getAll() {
    return facultyInfoRepository.findAll();
  }

  @Override
  public FacultyInfoEntity update(Integer id, FacultyInfoUpdateDTO updateDTO) {
    var entity = facultyInfoRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Faculty not found with id: " + id));

    entity.setName(updateDTO.getName());
    entity.setDescription(updateDTO.getDescription());

    return facultyInfoRepository.save(entity);
  }

  @Override
  public List<DoctorInfoEntity> getDoctorsInFaculty(Integer id) {
    return doctorInfoRepository.findByFacultyId(id);
  }

  @Override
  public void delete(Integer id) {
    if (!facultyInfoRepository.existsById(id)) {
      throw new EntityNotFoundException("FacultyInfo not found with id: " + id);
    }
    facultyInfoRepository.deleteById(id);
  }
}