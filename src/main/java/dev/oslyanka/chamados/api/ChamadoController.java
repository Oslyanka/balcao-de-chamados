package dev.oslyanka.chamados.api;

import dev.oslyanka.chamados.data.ChamadoRepository;
import dev.oslyanka.chamados.domain.Chamado;
import dev.oslyanka.chamados.domain.StatusChamado;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {
    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponse> criar(@Valid @RequestBody ChamadoRequest request) {
        Chamado chamado = repository.save(new Chamado(request.titulo(), request.descricao(), request.responsavel(), request.prioridade()));
        return ResponseEntity.created(URI.create("/api/chamados/" + chamado.getId())).body(ChamadoResponse.from(chamado));
    }

    @GetMapping
    public List<ChamadoResponse> listar(@RequestParam(required = false) StatusChamado status) {
        List<Chamado> chamados = status == null ? repository.findAll() : repository.findByStatusOrderByCriadoEmDesc(status);
        return chamados.stream().map(ChamadoResponse::from).toList();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ChamadoResponse> mudarStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest request) {
        return repository.findById(id)
                .map(chamado -> {
                    chamado.mudarStatus(request.status());
                    return ResponseEntity.ok(ChamadoResponse.from(repository.save(chamado)));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
