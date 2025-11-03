package br.com.cotiinformatica.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
public class MovimentacaoRequest {

    private String nome;
    private LocalDate data;
    private Double valor;
    private String tipo;
    private UUID categoriaId;
}
