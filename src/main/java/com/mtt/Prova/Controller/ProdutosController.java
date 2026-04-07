package com.mtt.Prova.Controller;

import com.mtt.Prova.Entity.ProdutosEntity;
import com.mtt.Prova.Service.ProdutosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutosController {
    @Autowired
    private ProdutosService produtosService;

    @PostMapping
    public ResponseEntity<ProdutosEntity> criarProduto(@RequestBody ProdutosEntity entity){
        ProdutosEntity produto = produtosService.criarProduto(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/{id}").buildAndExpand(produto.getId()).toUri();
        return ResponseEntity.created(uri).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutosEntity>> ListarProdutos(){
        List<ProdutosEntity> produtos = produtosService.ListarProdutos();
        return ResponseEntity.ok().body(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutosEntity> buscarProdutoId(@PathVariable Long id){
        try {
            ProdutosEntity produto = produtosService.buscarProdutoId(id);
            return ResponseEntity.ok().body(produto);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutosEntity> atualizarProduto(@RequestBody ProdutosEntity entity,
                                                           @PathVariable Long id){
        try {
            ProdutosEntity produto = produtosService.atualizarProduto(entity,id);
            return ResponseEntity.ok().body(produto);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarProduto(@PathVariable Long id){
        try {
            produtosService.deletarProduto(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

    }
}
