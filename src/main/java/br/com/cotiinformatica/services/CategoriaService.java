package br.com.cotiinformatica.services;

import br.com.cotiinformatica.dtos.CategoriaResponse;
import br.com.cotiinformatica.repositories.CategoriaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaResponse> consultar() {

        var mapper = new ModelMapper();

        var lista = new ArrayList<CategoriaResponse>();

        for (var categoria : categoriaRepository.findAll()) {

            lista.add(mapper.map(categoria, CategoriaResponse.class));

            //var response = new CategoriaResponse();
            //response.setId(categoria.getId());
            //response.setNome(categoria.getNome());
            //lista.add(response);
        }

        return lista;

    }

}
