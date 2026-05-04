package com.github.limaaa00.hamburgueria_api1.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(name = "nome_cliente", length = 100, columnDefinition = "char(100)", nullable = false)
    private String nomeCliente;
 
    @Column(name = "valor_total", nullable = false)
    private Double valorTotal;
 
    @Column(name = "status_pedido", length = 20, columnDefinition = "char(20)", nullable = false)
    private String status;
 
    @Column(name = "data_pedido", nullable = false)
    private LocalDateTime dataPedido;
 
    @Column(name = "observacao", length = 255, nullable = true)
    private String observacao;
 
    @Column(name = "endereco_entrega", length = 255, nullable = true)
    private String enderecoEntrega;
 
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public String getNomeCliente() {
        return nomeCliente;
    }
 
    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
 
    public Double getValorTotal() {
        return valorTotal;
    }
 
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
 
    public String getStatus() {
        return status;
    }
 
    public void setStatus(String status) {
        this.status = status;
    }
 
    public LocalDateTime getDataPedido() {
        return dataPedido;
    }
 
    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }
 
    public String getObservacao() {
        return observacao;
    }
 
    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
 
    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }
 
    public void setEnderecoEntrega(String enderecoEntrega) {
        this.enderecoEntrega = enderecoEntrega;
    }
}
