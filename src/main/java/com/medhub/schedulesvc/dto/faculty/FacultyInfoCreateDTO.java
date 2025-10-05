package com.medhub.schedulesvc.dto.faculty;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FacultyInfoCreateDTO {

  @NotBlank(message = "Name is required")
  private String name;
  @NotBlank(message = "Description is required")
  private String description;
}