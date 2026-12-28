package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import br.com.arrudabank.model.enums.StatusFatura;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fatura")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FaturaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idFatura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cartao_id", nullable = false)
    private CartaoEntity cartao;

    @Column(name = "mes_referencia", nullable = false)
    private Integer mesReferencia;

    @Column(name = "ano_referencia", nullable = false)
    private Integer anoReferencia;

    @Column(name = "data_fechamento")
    private LocalDate dataFechamento;

    @Column(name = "data_vencimento")
    private LocalDate dataVencimento;

    @Column(name = "valor_total", nullable = false, precision = 19, scale = 2)
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusFatura statusFatura;

    @PrePersist
    protected void aoCriar() {
        if (this.valorTotal == null) {
            this.valorTotal = BigDecimal.ZERO;
        }
        if (this.statusFatura == null) {
            this.statusFatura = StatusFatura.ABERTA;
        }
    }
}

