
package com.madoutfits.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

import java.math.BigDecimal;

@Entity
@Table(name = "produtoporpedido")
public class ProdutoPorPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Item")
    private Integer idItem;

    @Column(name = "Quantidade", nullable = false)
    @jakarta.validation.constraints.NotNull
    @jakarta.validation.constraints.Positive
    private Integer quantidade;

    @Column(name = "PrecoUnit", precision = 10, scale = 2, nullable = false)
    private BigDecimal precoUnit;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id_pedido", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "tamanho_produto_id_tamanho_produto",
            referencedColumnName = "id_tamanho",
            nullable = false
    )
    @jakarta.validation.constraints.NotNull
    private TamanhosProduto tamanhoProduto;


    // Construtor vazio
    public ProdutoPorPedido() {
    }


    // Construtor completo
    public ProdutoPorPedido(
            Integer quantidade,
            BigDecimal precoUnit,
            Pedido pedido,
            TamanhosProduto tamanhoProduto
    ) {
        this.quantidade = quantidade;
        this.precoUnit = precoUnit;
        this.pedido = pedido;
        this.tamanhoProduto = tamanhoProduto;
    }


    // Getters e Setters

    public Integer getIdItem() {
        return idItem;
    }

    public void setIdItem(Integer idItem) {
        this.idItem = idItem;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoUnit() {
        return precoUnit;
    }

    public void setPrecoUnit(BigDecimal precoUnit) {
        this.precoUnit = precoUnit;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public TamanhosProduto getTamanhoProduto() {
        return tamanhoProduto;
    }

    public void setTamanhoProduto(TamanhosProduto tamanhoProduto) {
        this.tamanhoProduto = tamanhoProduto;
    }
}
