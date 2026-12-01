
package br.com.faztudo.controller;

import br.com.faztudo.model.Usuario;
import br.com.faztudo.service.UsuarioService;
import br.com.faztudo.dto.UsuarioRespostaDTO;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @Valid @RequestBody Usuario usuario) {

        try {
            Usuario salvo = service.cadastrar(usuario);

            UsuarioRespostaDTO resposta = new UsuarioRespostaDTO(
                    salvo.getId(),
                    salvo.getNome(),
                    salvo.getEmail(),
                    salvo.getTipo()
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
