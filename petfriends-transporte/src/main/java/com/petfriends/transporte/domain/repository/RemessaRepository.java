package com.petfriends.transporte.domain.repository;

import com.petfriends.transporte.domain.model.Remessa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RemessaRepository extends JpaRepository<Remessa, Long> {
    
    Optional<Remessa> findByNumeroRastreio(String numeroRastreio);
}
