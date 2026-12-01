
package br.com.faztudo.dto;

import java.math.BigDecimal;

public record PropostaRespostaDTO(
        Long id,
        BigDecimal valor,
        String descricao,
        String status,
        Long servicoId,
        Long profissionalId
) {
}
