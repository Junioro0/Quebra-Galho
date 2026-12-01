
package br.com.faztudo.service;

import br.com.faztudo.model.Servico;
import br.com.faztudo.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository repository;

    public ServicoService(ServicoRepository repository) {
        this.repository = repository;
    }

    // Cadastrar um serviço
    public Servico cadastrar(Servico servico) {

        if (servico.getTitulo() == null ||
                servico.getTitulo().isBlank()) {
            throw new IllegalArgumentException(
                    "O título é obrigatório!");
        }

        if (servico.getPreco() == null ||
                servico.getPreco().signum() <= 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser maior que zero!");
        }

        if (servico.getContratante() == null ||
                servico.getContratante().getId() == null) {
            throw new IllegalArgumentException(
                    "Informe o contratante do serviço!");
        }

        return repository.save(servico);
    }

    // Listar todos os serviços
    public List<Servico> listarTodos() {
        return repository.findAll();
    }public Servico atualizarStatus(Long id, String status) {

        Servico servico = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Serviço não encontrado!"));

        if (!status.equals("ABERTO") &&
                !status.equals("FECHADO") &&
                !status.equals("CONCLUIDO")) {

            throw new IllegalArgumentException(
                    "Status inválido!");
        }

        servico.setStatus(status);

        return repository.save(servico);
    }

    // Listar serviços abertos
    public List<Servico> listarAbertos() {
        return repository.findByStatus("ABERTO");
    }

    // Buscar serviço pelo ID
    public Servico buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Serviço não encontrado!"));
    }

    // Buscar serviços por categoria
    public List<Servico> buscarPorCategoria(String categoria) {
        return repository.findByCategoria(categoria);
    }
}
