package br.com.fachini.coleta.domain;

public interface ColetaRepository {
    Coleta save(Coleta coleta);

    Iterable<Coleta> findAll();
}
