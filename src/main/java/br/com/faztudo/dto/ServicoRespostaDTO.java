
package br.com.faztudo.dto;

import java.math.BigDecimal;

public record ServicoRespostaDTO(
        Long id,
        String titulo,
        String descricao,
        String categoria,
        BigDecimal preco,
        String bairro,
        String status,
        Long contratanteId
) {
}
