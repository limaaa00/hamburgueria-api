package com.github.limaaa00.hamburgueria_api1.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "produtos")
public class Produto {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(name = "nome_produto", length = 100, columnDefinition = "char(100)", nullable = false)
    private String nome;
 
    @Column(name = "preco_produto", nullable = false)
    private Double preco;
 
    @Column(name = "categoria_produto", length = 50, columnDefinition = "char(50)", nullable = false)
    private String categoria;
 
    @Column(name = "descricao_produto", length = 255, nullable = true)
    private String descricao;
 
    @Column(name = "quantidade_estoque", nullable = false)
    private Integer quantidadeEstoque;
 

 
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public String getNome() {
        return nome;
    }
 
    public void setNome(String nome) {
        this.nome = nome;
    }
 
    public Double getPreco() {
        return preco;
    }
 
    public void setPreco(Double preco) {
        this.preco = preco;
    }
 
    public String getCategoria() {
        return categoria;
    }
 
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
 
    public String getDescricao() {
        return descricao;
    }
 
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
 
    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
 
    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
 

 

}