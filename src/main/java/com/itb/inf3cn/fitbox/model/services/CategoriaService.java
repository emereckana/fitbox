package com.itb.inf3cn.fitbox.model.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.itb.inf3cn.fitbox.model.entity.Categoria;
import com.itb.inf3cn.fitbox.model.entity.Produto;
import com.itb.inf3cn.fitbox.model.repository.ProdutoRepository;
import com.itb.inf3cn.fitbox.exceptions.*;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria finalById(Long id) {

        try {
            return categoriaRepository.finalById(id).get();
        } catch (Exception e) {
            throw new NotFound("Categoria não encontrado com o id" + id);
        }
    }

    @Transactional
    public Categoria save(Categoria categoria) {

        categoria.setCodStatus(true);
        return categoriaRepository.save(categoria);

    }
}
