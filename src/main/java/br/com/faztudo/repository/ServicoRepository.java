
package br.com.faztudo.repository;

import br.com.faztudo.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicoRepository extends JpaRepository<Servico, Long> {

    List<Servico> findByStatus(String status);

    List<Servico> findByCategoria(String categoria);
}

