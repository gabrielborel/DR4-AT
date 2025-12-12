package com.petfriends.almoxarifado.domain.repository;

import com.petfriends.almoxarifado.domain.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
    
    Optional<Estoque> findByProdutoId(String produtoId);
}
