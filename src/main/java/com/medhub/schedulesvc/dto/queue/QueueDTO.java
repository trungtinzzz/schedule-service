package com.medhub.schedulesvc.dto.queue;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Data;

@Data
public class QueueDTO {

  private UUID id;
  @NotNull(message = "Number is required")
  private Integer number;
  @NotNull(message = "Patient ID is required")
  private UUID patientId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}