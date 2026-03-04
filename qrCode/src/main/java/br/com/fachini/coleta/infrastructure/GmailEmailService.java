package br.com.fachini.coleta.infrastructure;

import br.com.fachini.coleta.domain.Coleta;
import br.com.fachini.coleta.domain.EmailService;
import br.com.fachini.coleta.domain.ItemColeta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class GmailEmailService implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(GmailEmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String remetente;

    public GmailEmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendRelatorioColeta(Coleta coleta) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(remetente);
            // Vamos enviar para o próprio remetente como teste, ou pode-se mudar para um
            // destino específico
            message.setTo(remetente);
            message.setSubject("Coleta de Dados - Fachini Logística - " + coleta.getId());

            StringBuilder body = new StringBuilder();
            body.append("Relatório de Coleta de Dados - Fachini Logística\n\n");

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            body.append("Data da exportação: ").append(coleta.getDataRegistro().format(dtf)).append("\n");
            body.append("Total de volumes lidos: ").append(coleta.getItens().size()).append("\n\n");
            body.append("===================================\n");
            body.append("CÓDIGO\t\t\t\tDATA/HORA\n");
            body.append("===================================\n");

            for (ItemColeta item : coleta.getItens()) {
                String dataStr = item.getDataLeitura() != null ? item.getDataLeitura().format(dtf) : "N/D";
                body.append(item.getCodigo()).append("\t\t").append(dataStr).append("\n");
            }

            message.setText(body.toString());
            mailSender.send(message);
            log.info("Email de coleta {} enviado com sucesso para {}", coleta.getId(), remetente);

        } catch (Exception e) {
            log.error("Erro ao enviar email da coleta {}: {}", coleta.getId(), e.getMessage());
            // Dependendo do requisito, poderia lançar exceção para fazer rollback ou apenas
            // logar
        }
    }
}
