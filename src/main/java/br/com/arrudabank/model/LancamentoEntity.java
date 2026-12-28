package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import br.com.arrudabank.model.enums.AcaoLancamento;
import jakarta.persistence.*;
import lombok.*;

/**
 * Ledger (extrato): registro imutável.
 * Um lançamento nunca é alterado nem apagado — se algo deu errado,
 * cria-se um novo lançamento de estorno no sentido contrário.
 */
@Entity
@Table(name = "lancamento")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LancamentoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idLancamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transacao_id", nullable = false, updatable = false)
    private TransacaoEntity transacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", nullable = false, updatable = false)
    private ContaEntity conta;

    @Enumerated(EnumType.STRING)
    @Column(name = "acao", nullable = false, length = 20, updatable = false)
    private AcaoLancamento acao;

    @Column(name = "valor", nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal valor;

    @Column(name = "saldo_anterior", nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal saldoAnterior;

    @Column(name = "saldo_posterior", nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal saldoPosterior;

    @Column(name = "acontecido_em", nullable = false, updatable = false)
    private Instant acontecidoEm;

    @PrePersist
    protected void aoCriar() {
        if (this.acontecidoEm == null) {
            this.acontecidoEm = Instant.now();
        }
    }
}

