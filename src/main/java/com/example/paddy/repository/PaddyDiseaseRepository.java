package com.example.paddy.repository;
import com.example.paddy.entity.PaddyDisease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface PaddyDiseaseRepository extends JpaRepository<PaddyDisease, Long> {
}
