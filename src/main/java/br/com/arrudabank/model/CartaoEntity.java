package br.com.arrudabank.model;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.arrudabank.model.enums.StatusCartao;
import br.com.arrudabank.model.enums.TipoCartao;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cartao")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartaoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID idCartao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", nullable = false)
    private ContaEntity conta;

    @Column(name = "ultimos_quatro_digitos", nullable = false, length = 4)
    private String ultimosQuatroDigitos;

    @Column(name = "limite_total", nullable = false, precision = 19, scale = 2)
    private BigDecimal limiteTotal;

    @Column(name = "limite_disponivel", nullable = false, precision = 19, scale = 2)
    private BigDecimal limiteDisponivel;

    @Column(name = "dia_fechamento", nullable = false)
    private Integer diaFechamento;

    @Column(name = "dia_vencimento", nullable = false)
    private Integer diaVencimento;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusCartao statusCartao;

    @Version
    @Column(name = "versao", nullable = false)
    private Long versao;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 40)
    private TipoCartao tipoCartao;

    @PrePersist
    protected void aoCriar() {
        if (this.statusCartao == null) {
            this.statusCartao = StatusCartao.ATIVO;
        }
        if (this.tipoCartao == null) {
            this.tipoCartao = TipoCartao.ARQUIBANCADA;
        }

        if (this.limiteDisponivel == null) {
            this.limiteDisponivel = this.limiteTotal;
        }
    }
}

