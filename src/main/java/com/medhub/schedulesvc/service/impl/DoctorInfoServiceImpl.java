package com.medhub.schedulesvc.service.impl;

import com.medhub.schedulesvc.client.AuthServiceClient;
import com.medhub.schedulesvc.dto.auth.CreateAuthProfileRequest;
import com.medhub.schedulesvc.dto.doctor.DoctorInfoCreateDTO;
import com.medhub.schedulesvc.dto.event.DoctorProfileEventType;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import com.medhub.schedulesvc.exception.DomainException;
import com.medhub.schedulesvc.exception.ErrorCode;
import com.medhub.schedulesvc.mapper.DoctorInfoMapper;
import com.medhub.schedulesvc.producer.impl.DoctorProfileEventProducer;
import com.medhub.schedulesvc.repository.DoctorInfoRepository;
import com.medhub.schedulesvc.repository.FacultyInfoRepository;
import com.medhub.schedulesvc.service.DoctorInfoService;
import feign.FeignException.BadRequest;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorInfoServiceImpl implements DoctorInfoService {

  private final DoctorInfoRepository doctorInfoRepository;
  private final AuthServiceClient authServiceClient;
  private final DoctorInfoMapper mapper;
  private final DoctorProfileEventProducer doctorProfileEventProducer;
  private final FacultyInfoRepository facultyInfoRepository;

  @Override
  public DoctorInfoEntity create(DoctorInfoCreateDTO createDTO) {
    var entity = DoctorInfoEntity.builder()
        .fullName(createDTO.getFullName())
        .email(createDTO.getEmail())
        .build();

    String doctorId = createAuthProfile(createDTO);
    entity.setId(UUID.fromString(doctorId));

    var savedEntity = doctorInfoRepository.save(entity);
    doctorProfileEventProducer.publishEvent(mapper.toEvent(savedEntity), DoctorProfileEventType.DOCTOR_PROFILE_CREATED.toString());
    return savedEntity;
  }

  @Override
  public DoctorInfoEntity get(UUID doctorId) {
    return doctorInfoRepository.findById(doctorId)
        .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));
  }

  @Override
  public List<DoctorInfoEntity> getAll() {
    return doctorInfoRepository.findAll();
  }

  @Override
  public DoctorInfoEntity addDoctorToFaculty(UUID doctorId, Integer facultyId) {
    var doctorInfoEntity = get(doctorId);
    var facultyInfoEntity = facultyInfoRepository.findById(facultyId)
        .orElseThrow(() -> new EntityNotFoundException("Faculty not found with id: " + facultyId));

    doctorInfoEntity.setFaculty(facultyInfoEntity);
    var savedEntity = doctorInfoRepository.save(doctorInfoEntity);
    doctorProfileEventProducer.publishEvent(mapper.toEvent(savedEntity), DoctorProfileEventType.DOCTOR_PROFILE_CREATED.toString());
    return savedEntity;
  }

  @Override
  public DoctorInfoEntity removeDoctorFromCurrentFaculty(UUID doctorId) {
    var doctorInfoEntity = get(doctorId);

    doctorInfoEntity.setFaculty(null);
    var savedEntity = doctorInfoRepository.save(doctorInfoEntity);
    doctorProfileEventProducer.publishEvent(mapper.toEvent(savedEntity), DoctorProfileEventType.DOCTOR_PROFILE_CREATED.toString());
    return savedEntity;
  }

  @Override
  public void delete(UUID doctorId) {
    if (!doctorInfoRepository.existsById(doctorId)) {
      throw new EntityNotFoundException("DoctorInfo not found with id: " + doctorId);
    }
    doctorInfoRepository.deleteById(doctorId);
  }

  private String createAuthProfile(DoctorInfoCreateDTO doctorInfoCreateDTO) {
    try {
      var createAuthProfileRequest = CreateAuthProfileRequest.builder()
          .email(doctorInfoCreateDTO.getEmail())
          .fullName(doctorInfoCreateDTO.getFullName())
          .role("DOCTOR")
          .build();
      var authProfile = authServiceClient.createAuthProfile(createAuthProfileRequest);
      return authProfile.getId();
    } catch (BadRequest e) {
      throw new DomainException(ErrorCode.DOCTOR_PROFILE_WITH_EMAIL_EXISTED);
    }
  }

}