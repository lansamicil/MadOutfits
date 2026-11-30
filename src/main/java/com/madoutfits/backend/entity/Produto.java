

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

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

@Entity
@Table(name = "produto")
public class Produto extends ItemComerciavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produto")
    private Integer idProduto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subCategoria_id_subCategoria", nullable = false)
    @jakarta.validation.constraints.NotNull
    private SubCategoria subCategoria;

    @OneToMany(mappedBy = "produto")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<TamanhosProduto> tamanhos = new ArrayList<>();


    // Construtor vazio
    public Produto() {
        super();
    }


    // Construtor completo
    public Produto(String nome, String descricao, BigDecimal preco,
                   SubCategoria subCategoria) {

        super(nome, descricao, preco);
        this.subCategoria = subCategoria;
    }


    // Getters e Setters

    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public SubCategoria getSubCategoria() {
        return subCategoria;
    }

    public void setSubCategoria(SubCategoria subCategoria) {
        this.subCategoria = subCategoria;
    }

    public List<TamanhosProduto> getTamanhos() {
        return tamanhos;
    }

    public void setTamanhos(List<TamanhosProduto> tamanhos) {
        this.tamanhos = tamanhos;
    }
}
