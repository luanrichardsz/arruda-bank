package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import br.com.arrudabank.model.enums.StatusConta;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "conta")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idConta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @Column(name = "numero_conta", nullable = false, unique = true)
    private Integer numeroConta;

    @Column(name = "agencia", nullable = false)
    private Integer agencia;

    @Column(name = "saldo_atual", nullable = false, precision = 19, scale = 2)
    private BigDecimal saldoAtual;

    @Column(name = "limite_emprestimo", nullable = false, precision = 19, scale = 2)
    private BigDecimal limiteEmprestimo;

    @Version
    @Column(name = "versao", nullable = false)
    private Long versao;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private Instant criadoEm;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusConta statusConta;

    @PrePersist
    protected void aoCriar() {
        if (this.criadoEm == null) {
            this.criadoEm = Instant.now();
        }
        if (this.statusConta == null) {
            this.statusConta = StatusConta.ATIVO;
        }
        if (this.saldoAtual == null) {
            this.saldoAtual = BigDecimal.ZERO;
        }
        if (this.limiteEmprestimo == null) {
            this.limiteEmprestimo = BigDecimal.ZERO;
        }
    }
}