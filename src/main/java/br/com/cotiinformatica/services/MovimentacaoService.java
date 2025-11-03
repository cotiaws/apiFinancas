package br.com.cotiinformatica.services;

import br.com.cotiinformatica.dtos.MovimentacaoRequest;
import br.com.cotiinformatica.dtos.MovimentacaoResponse;
import br.com.cotiinformatica.entities.Movimentacao;
import br.com.cotiinformatica.repositories.CategoriaRepository;
import br.com.cotiinformatica.repositories.MovimentacaoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MovimentacaoService {

    @Autowired //injeção de dependência
    private CategoriaRepository categoriaRepository;

    @Autowired //injeção de dependência
    private MovimentacaoRepository movimentacaoRepository;

    //Método para cadastrar movimentação
    public MovimentacaoResponse cadastrar(MovimentacaoRequest request) {

        //Criando uma instância do ModelMapper
        var mapper = new ModelMapper();

        //Copiar os dados do DTO request para a entidade movimentação
        var movimentacao = mapper.map(request, Movimentacao.class);

        //Precisamos buscar a categoria no banco de dados através do ID
        var categoria = categoriaRepository.findById(request.getCategoriaId());

        //Verificar se a categoria não existe
        if (categoria.isEmpty()) {
            //o comando throw new já encerra o método, não sendo necessário um else
            throw new IllegalArgumentException("Categoria não encontrada. Verifique o ID.");
        }

        //associar a movimentação com a categoria obtida do banco de dados
        //criando o relacionamento da movimentação com a categoria
        movimentacao.setCategoria(categoria.get());
        
        movimentacao.setId(null);

        //salvar a movimentação no banco de dados
        movimentacaoRepository.save(movimentacao);

        //retornar os dados da movimentação cadastrada
        return mapper.map(movimentacao, MovimentacaoResponse.class);
    }

    //Método para atualizar os dados de uma movimentação
    public MovimentacaoResponse atualizar(UUID id, MovimentacaoRequest request) {

        //Buscar a movimentação no banco de dados através do ID
        var movimentacao = movimentacaoRepository.findByIdMovimentacao(id);

        //verificar se a movimentação não foi encontrada
        if (movimentacao == null) {
            throw new IllegalArgumentException("Movimentação não encontrada para edição.");
        }

        //Copiar os dados do objeto request para a entidade Movimentação usando o ModelMapper
        var mapper = new ModelMapper();
        mapper.map(request, movimentacao);
        
        movimentacao.setId(id);

        //salvando e atualizando no banco de dados
        movimentacaoRepository.save(movimentacao);

        //retornar os dados da movimentação
        return mapper.map(movimentacao, MovimentacaoResponse.class);
    }

    //Método para excluir uma movimentação
    public MovimentacaoResponse excluir(UUID id) {

        //Buscar a movimentação no banco de dados através do ID
        var movimentacao = movimentacaoRepository.findByIdMovimentacao(id);

        //verificar se a movimentação não foi encontrada
        if (movimentacao == null) {
            throw new IllegalArgumentException("Movimentação não encontrada para exclusão.");
        }

        //excluindo e atualizando no banco de dados
        movimentacaoRepository.delete(movimentacao);

        //retornar os dados da movimentação
        var mapper = new ModelMapper();
        return mapper.map(movimentacao, MovimentacaoResponse.class);
    }

    //Método para consultar todas as movimentações
    public List<MovimentacaoResponse> consultar() {

        var mapper = new ModelMapper();
        var lista = new ArrayList<MovimentacaoResponse>();

        for (var movimentacao : movimentacaoRepository.findAllMovimentacoes()) {
            lista.add(mapper.map(movimentacao, MovimentacaoResponse.class));
        }

        return lista;
    }

    //Método para consultar 1 movimentação através do ID
    public MovimentacaoResponse obterPorId(UUID id) {

        //Consultar 1 movimentação no banco de dados através do ID
        var movimentacao = movimentacaoRepository.findByIdMovimentacao(id);

        //Verificando se a movimentação foi encontrada
        if (movimentacao != null) {
            var mapper = new ModelMapper();
            return mapper.map(movimentacao, MovimentacaoResponse.class);
        } else {
            return null;
        }
    }
}
