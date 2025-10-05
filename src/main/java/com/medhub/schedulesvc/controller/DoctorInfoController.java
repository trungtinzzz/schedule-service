package com.medhub.schedulesvc.controller;

import com.medhub.schedulesvc.dto.doctor.DoctorInfoCreateDTO;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import com.medhub.schedulesvc.service.DoctorInfoService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/doctor-info")
@RequiredArgsConstructor
public class DoctorInfoController {

  private final DoctorInfoService service;

  // Admin
  @PostMapping
  public ResponseEntity<DoctorInfoEntity> createDoctor(@Valid @RequestBody DoctorInfoCreateDTO createDTO) {
    return new ResponseEntity<>(service.create(createDTO), HttpStatus.CREATED);
  }

  // Admin, Doctor
  @GetMapping("/{doctorId}")
  public ResponseEntity<DoctorInfoEntity> getDoctorById(@PathVariable UUID doctorId) {
    return ResponseEntity.ok(service.get(doctorId));
  }

  // Admin
  @GetMapping
  public ResponseEntity<List<DoctorInfoEntity>> getAllDoctors() {
    return ResponseEntity.ok(service.getAll());
  }

  // Admin
  @PutMapping("/{doctorId}")
  public ResponseEntity<DoctorInfoEntity> addDoctorToFaculty(@PathVariable UUID doctorId, @RequestParam Integer facultyId) {
    return ResponseEntity.ok(service.addDoctorToFaculty(doctorId, facultyId));
  }

  // Admin
  @PutMapping("/{doctorId}/remove-faculty")
  public ResponseEntity<DoctorInfoEntity> removeDoctorFromCurrentFaculty(@PathVariable UUID doctorId) {
    return ResponseEntity.ok(service.removeDoctorFromCurrentFaculty(doctorId));
  }
}