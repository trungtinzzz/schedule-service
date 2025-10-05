package com.medhub.schedulesvc.dto.queue;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Data;

@Data
public class QueueUpdateDTO {

  @NotNull(message = "Number is required")
  private Integer number;
  @NotNull(message = "Patient ID is required")
  private UUID patientId;
}