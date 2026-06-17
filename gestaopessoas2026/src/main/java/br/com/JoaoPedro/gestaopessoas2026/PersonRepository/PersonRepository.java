package br.com.JoaoPedro.gestaopessoas2026.PersonRepository;


import org.springframework.data.jpa.repository.JpaRepository;
import br.com.JoaoPedro.gestaopessoas2026.model.Pessoa;

public interface PersonRepository extends JpaRepository<Pessoa, Long> {
}
