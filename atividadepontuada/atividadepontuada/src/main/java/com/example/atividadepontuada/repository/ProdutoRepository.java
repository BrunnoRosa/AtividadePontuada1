package com.example.atividadepontuada.repository;

import com.example.atividadepontuada.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

    boolean findByNome(String nome);
}
