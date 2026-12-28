package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import br.com.arrudabank.model.enums.StatusTransacao;
import br.com.arrudabank.model.enums.TipoTransacao;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transacao")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransacaoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idTransacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 40, updatable = false)
    private TipoTransacao tipoTransacao;

    // Único campo que pode mudar: PENDENTE -> PROCESSANDO -> CONCLUIDA / FALHOU / ESTORNADA
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusTransacao statusTransacao;

    @Column(name = "valor_total", nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal valorTotal;

    @Column(name = "chave_idempotencia", nullable = false, unique = true, length = 100, updatable = false)
    private String chaveIdempotencia;

    @Column(name = "descricao", nullable = false, length = 120)
    private String descricao;

    @Column(name = "acontecido_em", nullable = false, updatable = false)
    private Instant acontecidoEm;

    @PrePersist
    protected void aoCriar() {
        if (this.statusTransacao == null) {
            this.statusTransacao = StatusTransacao.PENDENTE;
        }
        if (this.acontecidoEm == null) {
            this.acontecidoEm = Instant.now();
        }
    }
}

