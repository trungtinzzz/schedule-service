package com.medhub.schedulesvc.repository;

import com.medhub.schedulesvc.entity.MedicalProfileEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalProfileRepository extends JpaRepository<MedicalProfileEntity, UUID> {

  Optional<MedicalProfileEntity> findByEmail(String email);
}