package br.com.JoaoPedro.gestaopessoas2026.services;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.JoaoPedro.gestaopessoas2026.PersonRepository.PersonRepository;
import br.com.JoaoPedro.gestaopessoas2026.exceptions.ResourceNotFoundException;
import br.com.JoaoPedro.gestaopessoas2026.model.Pessoa;

@Service
public class PessoaService {

    private Logger logger = Logger.getLogger(PessoaService.class.getName());


    @Autowired
    PersonRepository repository;

    public Pessoa buscarPorId(long id) {
        logger.info("Procurando uma pessoa pelo ID!");
        return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Não há registros para esse ID"));
    }

    public List<Pessoa> buscarTodas() {
        logger.info("Buscando Lista de Pessoas");
        return repository.findAll();
    }

    public Pessoa create(Pessoa pessoa) {

    logger.info("Criando uma nova entidade na base de dados");

    return repository.save(pessoa);
    }   

    public Pessoa criar(Pessoa pessoa) {
        logger.info("Criando uma nova pessoa na base de dados");
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa) {
    var entity = repository.findById(pessoa.getId()).orElseThrow(()-> new

ResourceNotFoundException("Não há registros para esse ID"));

entity.setNome(pessoa.getNome());
entity.setSobrenome(pessoa.getSobrenome());
entity.setEndereco(pessoa.getEndereco());
entity.setGenero(pessoa.getGenero());
return repository.save(entity);
    }

    public void deletar(long id) {
       logger.info("removendo Entidade na Base de Dados ID..: "+id);

    var entity = repository.findById(id).orElseThrow(()-> new
    ResourceNotFoundException("Não há Registros com esse ID"));

    repository.delete(entity);

}
}