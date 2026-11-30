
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

@Entity
@Table(name = "telefone")
public class Telefone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_telefone")
    private Integer idTelefone;

    @Column(name = "num_telefone", length = 45, nullable = false)
    @jakarta.validation.constraints.NotBlank
    @jakarta.validation.constraints.Size(max = 45)
    private String numTelefone;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Cliente_id_Telefone", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Cliente cliente;


    // Construtor vazio
    public Telefone() {
    }


    // Construtor completo
    public Telefone(String numTelefone, Cliente cliente) {
        this.numTelefone = numTelefone;
        this.cliente = cliente;
    }


    // Getters e Setters

    public Integer getIdTelefone() {
        return idTelefone;
    }

    public void setIdTelefone(Integer idTelefone) {
        this.idTelefone = idTelefone;
    }

    public String getNumTelefone() {
        return numTelefone;
    }

    public void setNumTelefone(String numTelefone) {
        this.numTelefone = numTelefone;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
