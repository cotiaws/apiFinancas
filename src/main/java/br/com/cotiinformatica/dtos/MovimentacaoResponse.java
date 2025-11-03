package br.com.cotiinformatica.dtos;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
public class MovimentacaoResponse {

    private UUID id;
    private String nome;
    private LocalDate data;
    private Double valor;
    private String tipo;
    private CategoriaResponse categoria;
}
