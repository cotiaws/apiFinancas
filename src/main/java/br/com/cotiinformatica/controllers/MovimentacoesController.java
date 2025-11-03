package br.com.cotiinformatica.controllers;

import br.com.cotiinformatica.dtos.MovimentacaoRequest;
import br.com.cotiinformatica.services.MovimentacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/movimentacoes")
public class MovimentacoesController {

    //injeção de dependência
    @Autowired
    private MovimentacaoService movimentacaoService;

    @PostMapping
    public ResponseEntity<?> post(@RequestBody MovimentacaoRequest request) {

        try {
            //Executando o cadastro e retornando a resposta
            return ResponseEntity.ok().body(movimentacaoService.cadastrar(request));
        } catch (IllegalArgumentException e) {
            //BAD REQUEST (ERRO 404 - Requisição inválida)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("{id}")
    public ResponseEntity<?> patch(@PathVariable UUID id, @RequestBody MovimentacaoRequest request) {

        try {
            //Executando a atualização e retornando a resposta
            return ResponseEntity.ok().body(movimentacaoService.atualizar(id, request));
        } catch (IllegalArgumentException e) {
            //BAD REQUEST (ERRO 404 - Requisição inválida)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {

        try {
            //Executando a exclusã e retornando a resposta
            return ResponseEntity.ok().body(movimentacaoService.excluir(id));
        } catch (IllegalArgumentException e) {
            //BAD REQUEST (ERRO 404 - Requisição inválida)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok().body(movimentacaoService.consultar());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        return ResponseEntity.ok().body(movimentacaoService.obterPorId(id));
    }
}
