
package br.com.faztudo.dto;

import br.com.faztudo.model.TipoUsuario;

public record UsuarioRespostaDTO(
        Long id,
        String nome,
        String email,
        TipoUsuario tipo
) {
}
