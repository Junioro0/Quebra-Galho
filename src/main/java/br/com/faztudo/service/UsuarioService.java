
package br.com.faztudo.service;

import br.com.faztudo.model.Usuario;
import br.com.faztudo.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository repository,
            PasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario cadastrar(Usuario usuario) {

        if (repository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "E-mail já cadastrado!");
        }

        usuario.setSenha(
                passwordEncoder.encode(usuario.getSenha())
        );

        return repository.save(usuario);
    }

    public Usuario autenticar(String email, String senha) {

        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "E-mail ou senha incorretos!"));

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new IllegalArgumentException(
                    "E-mail ou senha incorretos!");
        }

        return usuario;
    }

}
