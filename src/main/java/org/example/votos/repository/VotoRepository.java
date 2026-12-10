package org.example.votos.repository;

import org.example.votos.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByEmail(String email);
}