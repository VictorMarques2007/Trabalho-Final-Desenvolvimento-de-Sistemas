package com.victor.obra.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "parede")
public class Parede {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double comprimento;
    private double altura;
    private double espessura;

    private boolean temPorta;
    private double alturaPorta;
    private double larguraPorta;

    private boolean temJanela;
    private double alturaJanela;
    private double larguraJanela;

    // Dono do relacionamento: cada parede pertence a um unico orcamento.
    // @JsonIgnore evita recursao infinita ao serializar (parede -> orcamento -> paredes -> ...)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orcamento_id")
    @JsonIgnore
    private Orcamento orcamento;

    @Transient
    public double areaLiquida() {
        double area = comprimento * altura;

        if (temPorta) {
            area -= alturaPorta * larguraPorta;
        }

        if (temJanela) {
            area -= alturaJanela * larguraJanela;
        }

        return area;
    }

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getEspessura() { return espessura; }
    public void setEspessura(double espessura) { this.espessura = espessura; }

    public boolean isTemPorta() { return temPorta; }
    public void setTemPorta(boolean temPorta) { this.temPorta = temPorta; }

    public double getAlturaPorta() { return alturaPorta; }
    public void setAlturaPorta(double alturaPorta) { this.alturaPorta = alturaPorta; }

    public double getLarguraPorta() { return larguraPorta; }
    public void setLarguraPorta(double larguraPorta) { this.larguraPorta = larguraPorta; }

    public boolean isTemJanela() { return temJanela; }
    public void setTemJanela(boolean temJanela) { this.temJanela = temJanela; }

    public double getAlturaJanela() { return alturaJanela; }
    public void setAlturaJanela(double alturaJanela) { this.alturaJanela = alturaJanela; }

    public double getLarguraJanela() { return larguraJanela; }
    public void setLarguraJanela(double larguraJanela) { this.larguraJanela = larguraJanela; }

    public Orcamento getOrcamento() { return orcamento; }
    public void setOrcamento(Orcamento orcamento) { this.orcamento = orcamento; }
}
