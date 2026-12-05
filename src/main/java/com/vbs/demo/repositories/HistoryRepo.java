package com.vbs.demo.repositories;

import com.vbs.demo.models.History;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface HistoryRepo extends JpaRepository<History, Integer > {
}
