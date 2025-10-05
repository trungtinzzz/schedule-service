package com.medhub.schedulesvc.controller;

import com.medhub.schedulesvc.dto.queue.QueueCreateDTO;
import com.medhub.schedulesvc.entity.QueueEntity;
import com.medhub.schedulesvc.service.QueueService;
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
@RequestMapping("/queues")
@RequiredArgsConstructor
public class QueueController {
  private final QueueService service;

  // Admin, Receptionist
  @PostMapping
  public ResponseEntity<QueueEntity> create(@Valid @RequestBody QueueCreateDTO createDTO) {
    return new ResponseEntity<>(service.create(createDTO), HttpStatus.CREATED);
  }

  // Admin
  @GetMapping
  public ResponseEntity<List<QueueEntity>> getAll() {
    return ResponseEntity.ok(service.getAll());
  }

  // Patients
  @PutMapping("/{queueId}/cancel")
  public ResponseEntity<QueueEntity> cancelQueue(@RequestHeader("X-User-Id") UUID patientId, @PathVariable UUID queueId) {
    return ResponseEntity.ok(service.cancelQueue(patientId, queueId));
  }

  // Receptionists
  @PutMapping("/{queueId}/pass")
  public ResponseEntity<QueueEntity> passQueue(@PathVariable UUID queueId) {
    return ResponseEntity.ok(service.passQueue(queueId));
  }

  // Doctors
  @PutMapping("/{queueId}/finish")
  public ResponseEntity<QueueEntity> finishQueue(@RequestHeader("X-User-Id") UUID doctorId, @PathVariable UUID queueId) {
    return ResponseEntity.ok(service.finishQueue(doctorId, queueId));
  }

  // Doctors
  @GetMapping("/faculty/{facultyId}")
  public ResponseEntity<List<QueueEntity>> getByFacultyId(@PathVariable Integer facultyId) {
    return ResponseEntity.ok(service.getByFacultyId(facultyId));
  }

  @GetMapping("/faculty/me")
  public ResponseEntity<List<QueueEntity>> getByCurrentDoctorFaculty(@RequestHeader("X-User-Id") UUID doctorId) {
    return ResponseEntity.ok(service.getByCurrentDoctorFaculty(doctorId));
  }

  // Patients
  @GetMapping("/patient/{patientId}")
  public ResponseEntity<List<QueueEntity>> getByPatientId(@PathVariable UUID patientId) {
    return ResponseEntity.ok(service.getByPatientId(patientId));
  }

  // Admin
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}