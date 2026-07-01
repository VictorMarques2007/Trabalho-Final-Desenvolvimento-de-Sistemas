package com.victor.obra.dto;

import com.victor.obra.model.Parede;

import java.util.List;

/**
 * DTO usado pela tela de orcamento (Etapa 1) para submeter a "planta" da casa:
 * a lista de paredes informadas pelo usuario, mais os parametros de calculo.
 */
public class OrcamentoRequest {

    private String nomeUsuario;
    private List<Parede> paredes;
    private double alturaViga;
    private double alturaTijolo;
    private double larguraTijolo;

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public List<Parede> getParedes() { return paredes; }
    public void setParedes(List<Parede> paredes) { this.paredes = paredes; }

    public double getAlturaViga() { return alturaViga; }
    public void setAlturaViga(double alturaViga) { this.alturaViga = alturaViga; }

    public double getAlturaTijolo() { return alturaTijolo; }
    public void setAlturaTijolo(double alturaTijolo) { this.alturaTijolo = alturaTijolo; }

    public double getLarguraTijolo() { return larguraTijolo; }
    public void setLarguraTijolo(double larguraTijolo) { this.larguraTijolo = larguraTijolo; }
}
