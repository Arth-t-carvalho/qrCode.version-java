package br.com.fachini.coleta.infrastructure;

import br.com.fachini.coleta.domain.Coleta;
import br.com.fachini.coleta.domain.ColetaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryColetaRepository implements ColetaRepository {

    private final List<Coleta> bancoDeDados = new ArrayList<>();

    @Override
    public Coleta save(Coleta coleta) {
        bancoDeDados.add(coleta);
        return coleta;
    }

    @Override
    public Iterable<Coleta> findAll() {
        return bancoDeDados;
    }
}
