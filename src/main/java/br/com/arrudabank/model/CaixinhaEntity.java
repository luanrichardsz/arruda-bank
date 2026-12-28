package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "caixinha")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaixinhaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idCaixinha;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", nullable = false)
    private ContaEntity conta;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "saldo", nullable = false, precision = 19, scale = 2)
    private BigDecimal saldo;

    @Column(name = "meta", precision = 19, scale = 2)
    private BigDecimal meta;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private Instant criadoEm;

    @Version
    @Column(name = "versao", nullable = false)
    private Long versao;

    @PrePersist
    protected void aoCriar() {
        if (this.criadoEm == null) {
            this.criadoEm = Instant.now();
        }
        if (this.saldo == null) {
            this.saldo = BigDecimal.ZERO;
        }
    }
}

