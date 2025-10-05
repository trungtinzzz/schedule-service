package com.medhub.schedulesvc.dto.doctor;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Data;

@Data
public class DoctorInfoDTO {

  private UUID id;
  private String fullName;
  private String email;
  private Integer facultyId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}