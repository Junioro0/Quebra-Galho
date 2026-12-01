
package br.com.faztudo.controller;

import br.com.faztudo.dto.ServicoRespostaDTO;
import br.com.faztudo.model.Servico;
import br.com.faztudo.service.ServicoService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@CrossOrigin(origins = "*")
public class ServicoController {

    private final ServicoService service;

    public ServicoController(ServicoService service) {
        this.service = service;
    }

    private ServicoRespostaDTO converterDTO(Servico servico) {
        return new ServicoRespostaDTO(
                servico.getId(),
                servico.getTitulo(),
                servico.getDescricao(),
                servico.getCategoria(),
                servico.getPreco(),
                servico.getBairro(),
                servico.getStatus(),
                servico.getContratante().getId()
        );
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @Valid @RequestBody Servico servico) {

        try {
            Servico salvo = service.cadastrar(servico);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(converterDTO(salvo));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<ServicoRespostaDTO>> listarTodos() {
        List<ServicoRespostaDTO> resposta = service.listarTodos()
                .stream()
                .map(this::converterDTO)
                .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/abertos")
    public ResponseEntity<List<ServicoRespostaDTO>> listarAbertos() {
        List<ServicoRespostaDTO> resposta = service.listarAbertos()
                .stream()
                .map(this::converterDTO)
                .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        try {
            Servico servico = service.buscarPorId(id);

            return ResponseEntity.ok(converterDTO(servico));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ServicoRespostaDTO>> buscarPorCategoria(
            @PathVariable String categoria) {

        List<ServicoRespostaDTO> resposta =
                service.buscarPorCategoria(categoria)
                        .stream()
                        .map(this::converterDTO)
                        .toList();

        return ResponseEntity.ok(resposta);
    }@PutMapping("/{id}/status")
    public ResponseEntity<?> atualizarStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        try {
            Servico atualizado = service.atualizarStatus(id, status);

            return ResponseEntity.ok(converterDTO(atualizado));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
