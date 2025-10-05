// src/main/java/com/medhub/schedulesvc/controller/AppointmentController.java
package com.medhub.schedulesvc.controller;

import com.medhub.schedulesvc.dto.appointment.AppointmentCreateDTO;
import com.medhub.schedulesvc.entity.AppointmentEntity;
import com.medhub.schedulesvc.service.AppointmentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {
  // TODO: Missing API to get all appointments of patient
  private final AppointmentService service;

  // Admin, Doctors, Patients
  @PostMapping
  public ResponseEntity<AppointmentEntity> create(@Valid @RequestBody AppointmentCreateDTO createDTO) {
    return new ResponseEntity<>(service.create(createDTO), HttpStatus.CREATED);
  }

  // Authenticated
  @GetMapping("/{id}")
  public ResponseEntity<AppointmentEntity> get(@PathVariable UUID id) {
    return ResponseEntity.ok(service.get(id));
  }

  @GetMapping
  public ResponseEntity<List<AppointmentEntity>> getAll() {
    return ResponseEntity.ok(service.getAll());
  }

  // Admin, Doctors
  @PutMapping("/{id}/finish")
  public ResponseEntity<AppointmentEntity> finishAppointment(@RequestHeader("X-User-Id") UUID doctorID, @PathVariable UUID id) {
    return ResponseEntity.ok(service.finishAppointment(doctorID, id));
  }

  // Admin, Patients
  @PutMapping("/{id}/cancel")
  public ResponseEntity<AppointmentEntity> cancelAppointment(@RequestHeader("X-User-Id") UUID patientId, @PathVariable UUID id) {
    return ResponseEntity.ok(service.cancelAppointment(patientId, id));
  }

  // Admin, Doctors
  @GetMapping("/doctor/{doctorId}")
  public ResponseEntity<List<AppointmentEntity>> getByDoctorId(@PathVariable UUID doctorId) {
    return ResponseEntity.ok(service.getByDoctorId(doctorId));
  }

  // Admin, Doctors
  @GetMapping("/faculty/{facultyId}")
  public ResponseEntity<List<AppointmentEntity>> getNotFinishedByFacultyId(@PathVariable Integer facultyId) {
    return ResponseEntity.ok(service.getNotFinishedByFacultyId(facultyId));
  }

  // Admin, Doctors
  @GetMapping("/faculty/me")
  public ResponseEntity<List<AppointmentEntity>> getByCurrentDoctorFaculty(@RequestHeader("X-User-Id") UUID doctorID) {
    return ResponseEntity.ok(service.getByCurrentDoctorFaculty(doctorID));
  }

  // Admin, Patients
  @GetMapping("/patient")
  public ResponseEntity<List<AppointmentEntity>> getByPatientId(@RequestHeader("X-User-Id") UUID patientId) {
    return ResponseEntity.ok(service.getAppointmentsByPatient(patientId));
  }

  // Admin
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}