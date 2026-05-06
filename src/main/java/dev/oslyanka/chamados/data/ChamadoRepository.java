package dev.oslyanka.chamados.data;

import dev.oslyanka.chamados.domain.Chamado;
import dev.oslyanka.chamados.domain.StatusChamado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findByStatusOrderByCriadoEmDesc(StatusChamado status);
}
