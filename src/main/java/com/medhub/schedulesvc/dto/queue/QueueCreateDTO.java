package com.medhub.schedulesvc.dto.queue;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QueueCreateDTO {

  @NotNull(message = "Patient email is required")
  @Email(message = "Please enter a valid email")
  private String patientEmail;
  @NotNull(message = "Faculty ID is required")
  private Integer facultyId;
}