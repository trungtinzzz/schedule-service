package com.medhub.schedulesvc.event;

import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;

@Getter
public class PatientProfileEvent {

  private UUID profileId;
  private String fullName;
  private String email;
  private String phoneNumber;
  private LocalDate dateOfBirth;
  private String bloodType;
  private Double height;
  private Double weight;
  private String medicalNotes;
}