package br.com.JoaoPedro.gestaopessoas2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.JoaoPedro.gestaopessoas2026.model.Pessoa;
import br.com.JoaoPedro.gestaopessoas2026.services.PessoaService;
import br.com.JoaoPedro.gestaopessoas2026.services.ValidaIdService;
import br.com.JoaoPedro.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import br.com.JoaoPedro.gestaopessoas2026.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public Pessoa findById(@PathVariable (value = "id") String id) throws Exception{

if(!valida.validaId(id)) {
throw new RequisicaoInvalidaException("ID não é Válido");
}

Long idBD = valida.convertToLong(id);

return service.buscarPorId(idBD);

}

@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public List<Pessoa> findAllPersons(){

return service.buscarTodas();

}

@PostMapping(produces=MediaType.APPLICATION_JSON_VALUE,
consumes=MediaType.APPLICATION_JSON_VALUE)

public Pessoa create(@RequestBody Pessoa pessoa) {

return service.create(pessoa);
}

@PutMapping(produces=MediaType.APPLICATION_JSON_VALUE,
consumes=MediaType.APPLICATION_JSON_VALUE)

public Pessoa update(@RequestBody Pessoa pessoa) {

return service.atualizar(pessoa);

}

@DeleteMapping(value="/{id}")
public ResponseEntity<?> delete(@PathVariable (value = "id") String id)

throws Exception{

if(!valida.validaId(id)) {
throw new ResourceNotFoundException("ID não é Válido"); }

Long idBD = valida.convertToLong(id);

service.deletar(idBD);
return ResponseEntity.noContent().build();

}

}