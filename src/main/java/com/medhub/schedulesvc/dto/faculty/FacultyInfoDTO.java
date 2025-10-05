package com.medhub.schedulesvc.dto.faculty;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class FacultyInfoDTO {

  private Integer id;
  @NotBlank(message = "Name is required")
  private String name;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}