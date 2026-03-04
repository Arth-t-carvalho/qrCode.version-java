package br.com.fachini.coleta.application;

import br.com.fachini.coleta.domain.Coleta;
import br.com.fachini.coleta.domain.ColetaRepository;
import br.com.fachini.coleta.domain.EmailService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegistrarColetaUseCase {

    private final ColetaRepository coletaRepository;
    private final EmailService emailService;

    public RegistrarColetaUseCase(ColetaRepository coletaRepository, EmailService emailService) {
        this.coletaRepository = coletaRepository;
        this.emailService = emailService;
    }

    public Coleta executar(Coleta coleta) {
        coleta.generateId();
        coleta.setDataRegistro(LocalDateTime.now());

        Coleta salva = coletaRepository.save(coleta);
        emailService.sendRelatorioColeta(salva);

        return salva;
    }
}
