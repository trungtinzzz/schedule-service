package com.medhub.schedulesvc.dto.doctor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DoctorInfoUpdateDTO {

  @NotBlank
  private String fullName;
  @NotBlank
  private String email;
  @NotNull
  private Integer facultyId;
}