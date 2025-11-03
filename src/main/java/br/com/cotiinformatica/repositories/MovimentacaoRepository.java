package br.com.cotiinformatica.repositories;

import br.com.cotiinformatica.entities.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, UUID> {

    /*
        Consulta em linguagem JPQL que retorne os dados de movimentações
        com suas recpectivas categorias e em ordem crescente de data
     */
    @Query("""
                SELECT m FROM Movimentacao m
                JOIN FETCH m.categoria c
                ORDER BY m.data ASC
            """)
    List<Movimentacao> findAllMovimentacoes();

    /*
        Consulta em linguagem JPQL que retorne os dados de 1 movimentação
        com a respectiva categoria e filtrando pelo id da movimentação
     */
    @Query("""
                SELECT m FROM Movimentacao m
                JOIN FETCH m.categoria c
                WHERE m.id = :id
            """)
    Movimentacao findByIdMovimentacao(@Param("id") UUID id);
}
