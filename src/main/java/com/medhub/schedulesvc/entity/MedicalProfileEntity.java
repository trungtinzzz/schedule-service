package com.medhub.schedulesvc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medical_profile")
public class MedicalProfileEntity extends AuditableEntity {

  @Id
  @Column(nullable = false)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private UUID id;

  @NotBlank
  @Column(name = "full_name", nullable = false)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private String fullName;

  @Column(name = "blood_type", length = 3)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private String bloodType;

  @Column(name = "weight", scale = 2)
  @JdbcTypeCode(SqlTypes.DOUBLE)
  private Double weight;

  @Column(name = "height", scale = 2)
  @JdbcTypeCode(SqlTypes.DOUBLE)
  private Double height;

  @NotNull
  @Column(name = "date_of_birth", nullable = false)
  @JdbcTypeCode(SqlTypes.DATE)
  private LocalDate dateOfBirth;

  @Column(name = "phone_number", nullable = false, unique = true, length = 10)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private String phoneNumber;

  @Column(name = "email", nullable = false, unique = true)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private String email;

  @Column(name = "medical_notes", columnDefinition = "TEXT")
  private String medicalNotes;

}