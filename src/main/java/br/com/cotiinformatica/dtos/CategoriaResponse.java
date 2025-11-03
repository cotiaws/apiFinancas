package br.com.cotiinformatica.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class CategoriaResponse {

    private UUID id;
    private String nome;
    
}
