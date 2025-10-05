package com.medhub.schedulesvc.repository;

import com.medhub.schedulesvc.entity.FacultyInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyInfoRepository extends JpaRepository<FacultyInfoEntity, Integer> {

}