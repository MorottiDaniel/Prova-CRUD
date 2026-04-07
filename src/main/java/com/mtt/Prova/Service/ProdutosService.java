package com.mtt.Prova.Service;

import com.mtt.Prova.Entity.ProdutosEntity;
import com.mtt.Prova.Repository.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class ProdutosService {
    @Autowired
    private ProdutosRepository produtosRepository;

    public ProdutosEntity criarProduto(ProdutosEntity entity){
        return produtosRepository.save(entity);
    }

    public List<ProdutosEntity> ListarProdutos(){
        return produtosRepository.findAll();
    }

    public ProdutosEntity buscarProdutoId(Long id){
        return produtosRepository.findById(id).get();
    }

    public ProdutosEntity atualizarProduto(ProdutosEntity entity, Long id){
        ProdutosEntity produto = produtosRepository.findById(id).get();
        produto.setNome(entity.getNome());
        produto.setDescricao(entity.getDescricao());
        produto.setPreco(entity.getPreco());
        produto.setStatus(entity.getStatus());
        return produtosRepository.save(produto);
    }

    public void deletarProduto(Long id){
        ProdutosEntity produto = produtosRepository.findById(id).get();
        produtosRepository.delete(produto);
    }
}
