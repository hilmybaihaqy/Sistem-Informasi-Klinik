package com.clinic.system.repository;

import com.clinic.system.model.Resep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResepRepository extends JpaRepository<Resep, Long> {
}
