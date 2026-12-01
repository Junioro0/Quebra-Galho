
package br.com.faztudo.controller;

import br.com.faztudo.dto.PropostaRespostaDTO;
import br.com.faztudo.model.Proposta;
import br.com.faztudo.service.PropostaService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/propostas")
@CrossOrigin(origins = "*")
public class PropostaController {

    private final PropostaService service;

    public PropostaController(PropostaService service) {
        this.service = service;
    }

    private PropostaRespostaDTO converterDTO(Proposta proposta) {
        return new PropostaRespostaDTO(
                proposta.getId(),
                proposta.getValor(),
                proposta.getDescricao(),
                proposta.getStatus(),
                proposta.getServico().getId(),
                proposta.getProfissional().getId()
        );
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @Valid @RequestBody Proposta proposta) {

        try {
            Proposta salva = service.cadastrar(proposta);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(converterDTO(salva));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<PropostaRespostaDTO>> listarTodas() {
        return ResponseEntity.ok(
                service.listarTodas()
                        .stream()
                        .map(this::converterDTO)
                        .toList()
        );
    }

    @GetMapping("/servico/{servicoId}")
    public ResponseEntity<List<PropostaRespostaDTO>> listarPorServico(
            @PathVariable Long servicoId) {

        return ResponseEntity.ok(
                service.listarPorServico(servicoId)
                        .stream()
                        .map(this::converterDTO)
                        .toList()
        );
    }

    @GetMapping("/profissional/{profissionalId}")
    public ResponseEntity<List<PropostaRespostaDTO>> listarPorProfissional(
            @PathVariable Long profissionalId) {

        return ResponseEntity.ok(
                service.listarPorProfissional(profissionalId)
                        .stream()
                        .map(this::converterDTO)
                        .toList()
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> atualizarStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        try {
            Proposta atualizada =
                    service.atualizarStatus(id, status);

            return ResponseEntity.ok(converterDTO(atualizada));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
