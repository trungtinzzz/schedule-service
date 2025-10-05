package com.medhub.schedulesvc.dto.faculty;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FacultyInfoUpdateDTO {

  @NotBlank(message = "Faculty name is required")
  private String name;
  @NotBlank(message = "Faculty description is required")
  private String description;
}