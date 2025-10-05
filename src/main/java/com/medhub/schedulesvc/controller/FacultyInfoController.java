package com.medhub.schedulesvc.controller;

import com.medhub.schedulesvc.dto.faculty.FacultyInfoCreateDTO;
import com.medhub.schedulesvc.dto.faculty.FacultyInfoUpdateDTO;
import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import com.medhub.schedulesvc.entity.FacultyInfoEntity;
import com.medhub.schedulesvc.service.FacultyInfoService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/faculty-info")
@RequiredArgsConstructor
public class FacultyInfoController {

  private final FacultyInfoService service;

  // Admin
  @PostMapping
  public ResponseEntity<FacultyInfoEntity> create(@Valid @RequestBody FacultyInfoCreateDTO createDTO) {
    return new ResponseEntity<>(service.create(createDTO), HttpStatus.CREATED);
  }

  // Authenticated
  @GetMapping("/{id}")
  public ResponseEntity<FacultyInfoEntity> get(@PathVariable Integer id) {
    return ResponseEntity.ok(service.get(id));
  }

  // Authenticated
  @GetMapping
  public ResponseEntity<List<FacultyInfoEntity>> getAll() {
    return ResponseEntity.ok(service.getAll());
  }

  // Admin
  @PutMapping("/{id}")
  public ResponseEntity<FacultyInfoEntity> update(@PathVariable Integer id, @Valid @RequestBody FacultyInfoUpdateDTO updateDTO) {
    return ResponseEntity.ok(service.update(id, updateDTO));
  }

  // Admin, Receptionists, Doctors
  @GetMapping("/doctors/{id}")
  public ResponseEntity<List<DoctorInfoEntity>> getDoctorsInFaculty(@PathVariable Integer id) {
    return ResponseEntity.ok(service.getDoctorsInFaculty(id));
  }

  // Admin
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Integer id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}