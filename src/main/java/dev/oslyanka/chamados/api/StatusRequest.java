package dev.oslyanka.chamados.api;

import dev.oslyanka.chamados.domain.StatusChamado;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(@NotNull StatusChamado status) {
}
