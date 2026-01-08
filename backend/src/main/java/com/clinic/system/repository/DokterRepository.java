package com.clinic.system.repository;

import com.clinic.system.model.Dokter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DokterRepository extends JpaRepository<Dokter, Long> {
}
