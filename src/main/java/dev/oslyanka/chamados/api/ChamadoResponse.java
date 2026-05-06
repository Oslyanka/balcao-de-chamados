package dev.oslyanka.chamados.api;

import dev.oslyanka.chamados.domain.Chamado;
import dev.oslyanka.chamados.domain.Prioridade;
import dev.oslyanka.chamados.domain.StatusChamado;
import java.time.Instant;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String responsavel,
        Prioridade prioridade,
        StatusChamado status,
        Instant criadoEm
) {
    public static ChamadoResponse from(Chamado chamado) {
        return new ChamadoResponse(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getResponsavel(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getCriadoEm()
        );
    }
}
