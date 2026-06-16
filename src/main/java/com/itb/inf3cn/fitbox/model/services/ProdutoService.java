package com.itb.inf3cn.fitbox.model.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.itb.inf3cn.fitbox.model.entity.Produto;
import com.itb.inf3cn.fitbox.model.repository.CategoriaRepository;
import com.itb.inf3cn.fitbox.model.repository.ProdutoRepository;
import com.itb.inf3cn.fitbox.exceptions.*;

@Service
public class ProdutoService {

    private final ProdutoRepository ProdutoRepository;
    private final CategoriaService categoriaService;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaService categoriaService) {
        this.produtoRepository = produtoRepository;
        this.categoriaService = categoriaService;
    }

public Produto finalById(Long id) {

    try {
        return produtoRepository.finalById(id).get();
    } catch (Exception e) {
        throw new NotFound("Produto não encontrado com o id" + id);
    }
}

@Transactional
public Produto save(Produto produto) {
    produto.setCodStatus(true);

    if(produto.getCategoria() != null) {

        Categoria categoria = categoriaService.finalById(produto.getCategoria().getId());
        if(categoria == null) {
            throw new BadRequest("Não foi encontrado a categoria com o id " + produto.getCategoria().getId());
        }
    }

    return produtoRepository.save(produto);
}

public List<Produto> findAll() {
    return produtoRepository.findAll();
}

    
}
