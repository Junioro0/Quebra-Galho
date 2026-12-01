
package br.com.faztudo.service;

import br.com.faztudo.model.Proposta;
import br.com.faztudo.model.Servico;
import br.com.faztudo.model.Usuario;
import br.com.faztudo.repository.PropostaRepository;
import br.com.faztudo.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropostaService {

    private final PropostaRepository repository;
    private final ServicoRepository servicoRepository;

    public PropostaService(
            PropostaRepository repository,
            ServicoRepository servicoRepository) {

        this.repository = repository;
        this.servicoRepository = servicoRepository;
    }

    public Proposta cadastrar(Proposta proposta) {

        if (proposta.getValor() == null ||
                proposta.getValor().signum() <= 0) {
            throw new IllegalArgumentException(
                    "O valor deve ser maior que zero!");
        }

        if (proposta.getServico() == null ||
                proposta.getServico().getId() == null) {
            throw new IllegalArgumentException(
                    "Informe o serviço da proposta!");
        }

        if (proposta.getProfissional() == null ||
                proposta.getProfissional().getId() == null) {
            throw new IllegalArgumentException(
                    "Informe o profissional!");
        }

        Servico servico = servicoRepository
                .findById(proposta.getServico().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Serviço não encontrado!"));

        if (!"ABERTO".equals(servico.getStatus())) {
            throw new IllegalArgumentException(
                    "Não é possível enviar proposta para um serviço fechado!");
        }

        Usuario contratante = servico.getContratante();
        Usuario profissional = proposta.getProfissional();
        if (profissional.getTipo() != br.com.faztudo.model.TipoUsuario.PROFISSIONAL) {
            throw new IllegalArgumentException(
                    "Somente profissionais podem enviar propostas!");
        }

        if (contratante.getId().equals(profissional.getId())) {
            throw new IllegalArgumentException(
                    "O contratante não pode enviar proposta para o próprio serviço!");
        }

        proposta.setServico(servico);

        return repository.save(proposta);
    }

    public List<Proposta> listarTodas() {
        return repository.findAll();
    }

    public List<Proposta> listarPorServico(Long servicoId) {
        return repository.findByServicoId(servicoId);
    }

    public List<Proposta> listarPorProfissional(Long profissionalId) {
        return repository.findByProfissionalId(profissionalId);
    }

    public Proposta atualizarStatus(Long id, String status) {

        Proposta proposta = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Proposta não encontrada!"));

        if (!status.equals("ACEITA") &&
                !status.equals("RECUSADA")) {
            throw new IllegalArgumentException(
                    "Status inválido!");
        }

        proposta.setStatus(status);

        return repository.save(proposta);
    }
}
