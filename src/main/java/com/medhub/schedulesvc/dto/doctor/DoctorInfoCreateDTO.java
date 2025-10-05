package com.medhub.schedulesvc.dto.doctor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DoctorInfoCreateDTO {

  @NotBlank(message = "Full name is required")
  private String fullName;
  @NotBlank(message = "Email is required")
  @Email(message = "Invalid email format")
  private String email;
}