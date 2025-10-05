package com.medhub.schedulesvc.mapper;

import com.medhub.schedulesvc.entity.MedicalProfileEntity;
import com.medhub.schedulesvc.event.PatientProfileEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientProfileMapper {
  @Mapping(target = "id", source = "profileId")
  MedicalProfileEntity toMedicalProfileEntity(PatientProfileEvent event);
}
