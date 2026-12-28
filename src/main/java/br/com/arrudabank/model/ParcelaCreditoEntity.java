package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import br.com.arrudabank.model.enums.StatusParcela;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parcela_credito")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParcelaCreditoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idParcela;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fatura_id", nullable = false)
    private FaturaEntity fatura;

    @Column(name = "descricao", nullable = false, length = 120)
    private String descricao;

    @Column(name = "numero_parcela", nullable = false)
    private Integer numeroParcela;

    @Column(name = "total_parcelas", nullable = false)
    private Integer totalParcelas;

    @Column(name = "valor", nullable = false, precision = 19, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusParcela statusParcela;

    @Column(name = "data_compra", updatable = false)
    private Instant dataCompra;

    @PrePersist
    protected void aoCriar() {
        if (this.statusParcela == null) {
            this.statusParcela = StatusParcela.PENDENTE;
        }
        if (this.dataCompra == null) {
            this.dataCompra = Instant.now();
        }
    }
}

