package com.lojinha.app.produto.service;

import com.lojinha.app.common.exception.ProdutoNaoEncontradoException;
import com.lojinha.app.produto.model.Produto;
import com.lojinha.app.produto.dto.ProdutoRequest;
import com.lojinha.app.produto.dto.ProdutoResponse;
import com.lojinha.app.produto.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponse criar(ProdutoRequest request) {

        Produto produto = new Produto(
                request.nome(),
                request.preco()
        );

        Produto salvo = produtoRepository.save(produto);

        return new ProdutoResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getPreco()
        );
    }

    public List<ProdutoResponse> listar() {

        return produtoRepository.findAll()
                .stream()
                .map(produto -> new ProdutoResponse(
                        produto.getId(),
                        produto.getNome(),
                        produto.getPreco()
                ))
                .toList();
    }

    public ProdutoResponse buscarPorId(Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow( () ->
                        new ProdutoNaoEncontradoException(id));

        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getPreco()
        );
    }

    public void deletar(Long id) {

        if(!produtoRepository.existsById(id)) {
            throw new ProdutoNaoEncontradoException(id);
        }

        produtoRepository.deleteById(id);
    }

    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new ProdutoNaoEncontradoException(id));

        produto.setNome(request.nome());
        produto.setPreco(request.preco());

        Produto atualizado = produtoRepository.save(produto);

        return new ProdutoResponse(
                atualizado.getId(),
                atualizado.getNome(),
                atualizado.getPreco()
        );
    }

    public List<ProdutoResponse> buscarPorNomeEPreco(
            String nome,
            BigDecimal preco
    ) {
        return produtoRepository
                .findByNomeContainingAndPrecoGreaterThan(nome, preco)
                .stream()
                .map(produto -> new ProdutoResponse(
                        produto.getId(),
                        produto.getNome(),
                        produto.getPreco()
                ))
                .toList();
    }

    public Page<ProdutoResponse> listarPaginado(Pageable pageable) {

        return produtoRepository.findAll(pageable)
                .map(produto -> new ProdutoResponse(
                        produto.getId(),
                        produto.getNome(),
                        produto.getPreco()
                ));
    }
}