package br.com.fachini.coleta.infrastructure;

import br.com.fachini.coleta.application.RegistrarColetaUseCase;
import br.com.fachini.coleta.domain.Coleta;
import br.com.fachini.coleta.domain.ColetaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coletas")
public class ColetaController {

    private final RegistrarColetaUseCase registrarColetaUseCase;
    private final ColetaRepository coletaRepository; // Apenas para debug/consulta se necessario

    public ColetaController(RegistrarColetaUseCase registrarColetaUseCase, ColetaRepository coletaRepository) {
        this.registrarColetaUseCase = registrarColetaUseCase;
        this.coletaRepository = coletaRepository;
    }

    @PostMapping
    public ResponseEntity<Coleta> registrar(@RequestBody Coleta coleta) {
        Coleta salvo = registrarColetaUseCase.executar(coleta);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<Iterable<Coleta>> listarTodas() {
        return ResponseEntity.ok(coletaRepository.findAll());
    }
}
