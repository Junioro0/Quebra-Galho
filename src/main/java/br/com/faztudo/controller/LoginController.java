
package br.com.faztudo.controller;

import br.com.faztudo.dto.LoginRequestDTO;
import br.com.faztudo.dto.UsuarioRespostaDTO;
import br.com.faztudo.model.Usuario;
import br.com.faztudo.service.UsuarioService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "*")
public class LoginController {

    private final UsuarioService service;

    public LoginController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> login(
            @RequestBody LoginRequestDTO dados) {

        try {
            Usuario usuario = service.autenticar(
                    dados.email(),
                    dados.senha()
            );

            UsuarioRespostaDTO resposta =
                    new UsuarioRespostaDTO(
                            usuario.getId(),
                            usuario.getNome(),
                            usuario.getEmail(),
                            usuario.getTipo()
                    );

            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}
