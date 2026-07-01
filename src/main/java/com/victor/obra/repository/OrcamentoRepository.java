package com.victor.obra.repository;

import com.victor.obra.model.Orcamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {

    // Busca por nome do usuario (parcial e sem diferenciar maiusculas/minusculas)
    List<Orcamento> findByNomeUsuarioContainingIgnoreCase(String nomeUsuario);
}
