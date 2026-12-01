
package br.com.faztudo.repository;

import br.com.faztudo.model.Proposta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropostaRepository
        extends JpaRepository<Proposta, Long> {

    List<Proposta> findByServicoId(Long servicoId);

    List<Proposta> findByProfissionalId(Long profissionalId);

    List<Proposta> findByStatus(String status);
}
