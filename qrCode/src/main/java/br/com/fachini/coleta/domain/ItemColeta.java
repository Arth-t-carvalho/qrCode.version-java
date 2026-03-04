package br.com.fachini.coleta.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemColeta {
    private String codigo;
    private LocalDateTime dataLeitura;
}
