
package com.madoutfits.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer idPedido;

    @Column(name = "data_pedido", nullable = false)
    private LocalDate dataPedido;

    @Column(name = "valor_total", precision = 10, scale = 2, nullable = false)
    @jakarta.validation.constraints.DecimalMin("0.00")
    private BigDecimal valorTotal;

    @Column(name = "status", length = 45, nullable = false)
    @jakarta.validation.constraints.Size(max = 45)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Cliente_id_Pedido", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_endereco_pedido", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Endereco endereco;

    @OneToMany(mappedBy = "pedido")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<ProdutoPorPedido> produtos = new ArrayList<>();

    @OneToMany(mappedBy = "pedido")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Pagamento> pagamentos = new ArrayList<>();


    // Construtor vazio
    public Pedido() {
    }


    // Construtor completo
    public Pedido(
            LocalDate dataPedido,
            BigDecimal valorTotal,
            String status,
            Cliente cliente,
            Endereco endereco
    ) {
        this.dataPedido = dataPedido;
        this.valorTotal = valorTotal;
        this.status = status;
        this.cliente = cliente;
        this.endereco = endereco;
    }


    // Getters e Setters

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<ProdutoPorPedido> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ProdutoPorPedido> produtos) {
        this.produtos = produtos;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<Pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }
}
