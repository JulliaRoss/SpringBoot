package br.com.jullia.spring_boot_essencials.controller;

import br.com.jullia.spring_boot_essencials.database.model.ProdutoEntity;
import br.com.jullia.spring_boot_essencials.dto.ProdutoDTO;
import br.com.jullia.spring_boot_essencials.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> findAll(){
        return new ResponseEntity<>(produtoService.findAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProdutoEntity> createProduct(@RequestBody ProdutoDTO produto){
        return new ResponseEntity<>(produtoService.createProduct(produto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoEntity> updateProduct(@RequestBody ProdutoDTO produto, @PathVariable Integer id){
        return new ResponseEntity<>(produtoService.updateProduct(produto, id) , HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id){
        produtoService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }



}


