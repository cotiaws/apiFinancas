package br.com.cotiinformatica.controllers;

import br.com.cotiinformatica.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriasController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping()
    public ResponseEntity<?> getAll() {

        return ResponseEntity.ok().body(categoriaService.consultar());
    }
}
