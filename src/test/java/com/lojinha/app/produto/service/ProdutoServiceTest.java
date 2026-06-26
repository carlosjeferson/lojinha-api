package com.lojinha.app.produto.service;

import com.lojinha.app.produto.dto.ProdutoRequest;
import com.lojinha.app.produto.dto.ProdutoResponse;
import com.lojinha.app.produto.model.Produto;
import com.lojinha.app.produto.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void deveCriarProduto() {

        ProdutoRequest request = new ProdutoRequest(
                "Notebook Dell",
                new BigDecimal("4500.00")
        );

        Produto produtoSalvo = new Produto(
                "Notebook Dell",
                new BigDecimal("4500.00")
        );

        ReflectionTestUtils.setField(produtoSalvo, "id", 1L);

        when(produtoRepository.save(any(Produto.class)))
                .thenReturn(produtoSalvo);

        ProdutoResponse response = produtoService.criar(request);

        assertEquals(1L, response.id());
        assertEquals("Notebook Dell", response.nome());
        assertEquals(new BigDecimal("4500.00"), response.preco());

        verify(produtoRepository, times(1)).save(any(Produto.class));
    }

    @Test
    void deveBuscarProdutosPorNomeEPreco(){
        String nome = "note";
        BigDecimal preco = new BigDecimal("5000");

        Produto p1 = new Produto("Notebook Dell", new BigDecimal("4500"));
        ReflectionTestUtils.setField(p1, "id", 1L);

        Produto p2 = new Produto("Notebook Acer", new BigDecimal("3200"));
        ReflectionTestUtils.setField(p2, "id", 2L);

        List<Produto> produtosMockados = List.of(p1, p2);

        when(produtoRepository.findByNomeContainingAndPrecoGreaterThan(nome, preco))
                .thenReturn(produtosMockados);

        List<ProdutoResponse> response = produtoService.buscarPorNomeEPreco(nome, preco);

        assertEquals(2, response.size());
        assertEquals("Notebook Dell", response.get(0).nome());
        assertEquals(new BigDecimal("4500"), response.get(0).preco());
        assertEquals("Notebook Acer", response.get(1).nome());
        assertEquals(new BigDecimal("3200"), response.get(1).preco());

        verify(produtoRepository, times(1))
                .findByNomeContainingAndPrecoGreaterThan(nome, preco);

    }

    @Test
    void deveListarProdutosComPaginacao() {

        Produto p1 = new Produto("Notebook Dell", new BigDecimal("4500"));
        ReflectionTestUtils.setField(p1, "id", 1L);

        Produto p2 = new Produto("Notebook Acer", new BigDecimal("3200"));
        ReflectionTestUtils.setField(p2, "id", 2L);

        Produto p3 = new Produto("Notebook Samsung", new BigDecimal("3700"));
        ReflectionTestUtils.setField(p3, "id", 3L);

        Produto p4 = new Produto("Notebook Lenovo", new BigDecimal("3400"));
        ReflectionTestUtils.setField(p4, "id", 4L);

        List<Produto> produtos = List.of(p1, p2, p3, p4);

        Page<Produto> pageMock = new PageImpl<>(produtos);

        when(produtoRepository.findAll(any(Pageable.class)))
                .thenReturn(pageMock);

        Page<ProdutoResponse> response =
                produtoService.listarPaginado(PageRequest.of(0, 4));

        assertEquals(4, response.getContent().size());

        assertEquals("Notebook Dell", response.getContent().get(0).nome());
        assertEquals("Notebook Acer", response.getContent().get(1).nome());
        assertEquals("Notebook Samsung", response.getContent().get(2).nome());
        assertEquals("Notebook Lenovo", response.getContent().get(3).nome());

        verify(produtoRepository, times(1))
                .findAll(any(Pageable.class));
    }
}