package com.victor.obra.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um orcamento calculado para uma obra residencial.
 * O "numero do orcamento" mencionado no enunciado e o proprio id gerado pelo banco,
 * usado para permitir a busca posterior (por numero ou por nome do usuario).
 */
@Entity
@Table(name = "orcamento")
public class Orcamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeUsuario;

    @Column(nullable = false)
    private LocalDateTime dataCriacao;

    private double alturaViga;
    private double alturaTijolo;
    private double larguraTijolo;

    private double volumeConcreto;
    private int quantidadeTijolos;

    // Relacionamento 1:N -> um orcamento tem varias paredes (a "planta" informada pelo usuario)
    @OneToMany(mappedBy = "orcamento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Parede> paredes = new ArrayList<>();

    public Orcamento() {
    }

    @PrePersist
    public void prePersist() {
        if (dataCriacao == null) {
            dataCriacao = LocalDateTime.now();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public double getAlturaViga() { return alturaViga; }
    public void setAlturaViga(double alturaViga) { this.alturaViga = alturaViga; }

    public double getAlturaTijolo() { return alturaTijolo; }
    public void setAlturaTijolo(double alturaTijolo) { this.alturaTijolo = alturaTijolo; }

    public double getLarguraTijolo() { return larguraTijolo; }
    public void setLarguraTijolo(double larguraTijolo) { this.larguraTijolo = larguraTijolo; }

    public double getVolumeConcreto() { return volumeConcreto; }
    public void setVolumeConcreto(double volumeConcreto) { this.volumeConcreto = volumeConcreto; }

    public int getQuantidadeTijolos() { return quantidadeTijolos; }
    public void setQuantidadeTijolos(int quantidadeTijolos) { this.quantidadeTijolos = quantidadeTijolos; }

    public List<Parede> getParedes() { return paredes; }
    public void setParedes(List<Parede> paredes) { this.paredes = paredes; }

    /**
     * Associa a lista de paredes a este orcamento, garantindo o vinculo
     * bidirecional exigido pelo JPA para persistir corretamente o relacionamento.
     */
    public void adicionarParedes(List<Parede> novasParedes) {
        this.paredes = new ArrayList<>();
        for (Parede p : novasParedes) {
            p.setOrcamento(this);
            this.paredes.add(p);
        }
    }
}
