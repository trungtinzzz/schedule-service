package com.medhub.schedulesvc.mapper;

import com.medhub.schedulesvc.dto.event.DoctorProfileEvent;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorInfoMapper {

  @Mapping(source = "faculty.id", target = "facultyId")
  DoctorProfileEvent toEvent(DoctorInfoEntity entity);
}