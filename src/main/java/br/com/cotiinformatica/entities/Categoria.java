package br.com.cotiinformatica.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@Entity //mapeando a entidade no banco de dados
@Table(name = "categoria") //nome da tabela
public class Categoria {
    @Id //chave primária
    @GeneratedValue(strategy = GenerationType.UUID)
//gerar o id automaticamente
    @Column(name = "id") //nome da coluna na tabela
    private UUID id;
    @Column(name = "nome", length = 50, nullable = false)
//campo da tabela
    private String nome;
}