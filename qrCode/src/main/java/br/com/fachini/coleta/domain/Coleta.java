package br.com.fachini.coleta.domain;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class Coleta {
    private String id;
    private LocalDateTime dataRegistro;
    private List<ItemColeta> itens;

    public void generateId() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
    }
}
