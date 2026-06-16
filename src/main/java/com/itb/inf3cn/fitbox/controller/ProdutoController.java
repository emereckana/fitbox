package com.itb.inf3cn.fitbox.controller;

import org.springframework.web.bind.annotation.*;

import com.itb.inf3cn.fitbox.model.entity.Produto;
import com.itb.inf3cn.fitbox.model.services.CategoriaService;
import com.itb.inf3cn.fitbox.model.services.ProdutoService;
import com.itb.inf3cn.fitbox.dto.produto;
import com.itb.inf3cn.fitbox.dto.produto.ProdutoRequest;

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    private final ProdutoService ProdutoService;
    private final CategoriaService categoriaService;

    public ProdutoController(ProdutoService produtoService, CategoriaService categoriaService) {
        this.produtoService = produtoService;
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity <Object> saveProduto(@RequestBody ProdutoRequest prodtoRequest) {
        Produto produto = criarProduto(prodtoRequest);

        return null;
    }

    private Produto criarProduto (ProdutoRequest produtoRequest) {

        Produto produto = new Produto();

        produto.setNome(prodtoRequest.getNome());
        produto.setDescricao(produtoRequest.getDescricao());
        produto.setTipo(produtoRequest.getTipo());
        produto.setValorVenda(produtoRequest.getValorVenda());
        produto.setValorCompra(produtoRequest.getValorCompra());
        produto.setQuantidadeEstoque(produtoRequest.getQuantidadeEstoque());

        return produto
    }

}
