package com.medhub.schedulesvc.repository;

import com.medhub.schedulesvc.entity.DoctorInfoEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorInfoRepository extends JpaRepository<DoctorInfoEntity, UUID> {

  @Query("SELECT d FROM DoctorInfoEntity d WHERE d.faculty.id = :facultyId")
  List<DoctorInfoEntity> findByFacultyId(@Param("facultyId") Integer facultyId);
}