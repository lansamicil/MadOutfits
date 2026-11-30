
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
@Table(name = "endereco")
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_endereco")
    private Integer idEndereco;

    @Column(name = "rua", length = 40, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String rua;

    @Column(name = "numero", length = 45, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String numero;

    @Column(name = "bairro", length = 45, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String bairro;

    @Column(name = "cep", length = 9, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String cep;

    @Column(name = "identificacaoEndereco", length = 45, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String identificacaoEndereco;

    @Column(name = "cidade", length = 45, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String cidade;

    @Column(name = "estado", length = 2, nullable = false)
    @jakarta.validation.constraints.NotBlank
    private String estado;

    @Column(name = "complemento", length = 45)
    private String complemento;

    @Column(name = "nome_destinatario", length = 45)
    private String nomeDestinatario;

    @Column(name = "principal", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Boolean principal;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Cliente_id_cliente", nullable = false)
    @jakarta.validation.constraints.NotNull
    private Cliente cliente;


    // Construtor vazio
    public Endereco() {
    }


    // Construtor completo
    public Endereco(
            String rua,
            String numero,
            String bairro,
            String cep,
            String identificacaoEndereco,
            String cidade,
            String estado,
            String complemento,
            String nomeDestinatario,
            Boolean principal,
            Cliente cliente
    ) {
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cep = cep;
        this.identificacaoEndereco = identificacaoEndereco;
        this.cidade = cidade;
        this.estado = estado;
        this.complemento = complemento;
        this.nomeDestinatario = nomeDestinatario;
        this.principal = principal;
        this.cliente = cliente;
    }


    // Getters e Setters

    public Integer getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(Integer idEndereco) {
        this.idEndereco = idEndereco;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getIdentificacaoEndereco() {
        return identificacaoEndereco;
    }

    public void setIdentificacaoEndereco(String identificacaoEndereco) {
        this.identificacaoEndereco = identificacaoEndereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getNomeDestinatario() {
        return nomeDestinatario;
    }

    public void setNomeDestinatario(String nomeDestinatario) {
        this.nomeDestinatario = nomeDestinatario;
    }

    public Boolean getPrincipal() {
        return principal;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}


