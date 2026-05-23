package com.tecsup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tecsup.model.AuditoriaLog;

public interface AuditoriaLogRepository extends JpaRepository<AuditoriaLog, Long> {
}