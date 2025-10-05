package com.medhub.schedulesvc.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.medhub.schedulesvc.dto.QueueStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "queue")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueueEntity extends AuditableEntity {

  @Id
  @Column(nullable = false)
  @GeneratedValue(strategy = GenerationType.AUTO)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private UUID id;

  @Column(name = "number", nullable = false)
  private int number;

  @ManyToOne
  private MedicalProfileEntity patient;

  @ColumnDefault("'QUEUED")
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private QueueStatus status;

  @ManyToOne
  private DoctorInfoEntity doctor;

  @JsonIgnore
  @ManyToOne(optional = false)
  private FacultyInfoEntity faculty;
}