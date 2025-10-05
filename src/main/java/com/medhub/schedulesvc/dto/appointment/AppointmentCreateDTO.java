package com.medhub.schedulesvc.dto.appointment;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Data;

@Data
public class AppointmentCreateDTO {

  @NotNull(message = "Patient ID is required")
  private UUID patientId;
  @NotNull(message = "Appointment date is required")
  private LocalDate appointmentDate;
  @NotNull(message = "Faculty ID is required")
  private Integer facultyId;
}