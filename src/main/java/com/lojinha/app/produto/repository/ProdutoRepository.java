package com.lojinha.app.produto.repository;

import com.lojinha.app.produto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNomeContainingAndPrecoGreaterThan(
            String nome,
            BigDecimal preco
    );
}