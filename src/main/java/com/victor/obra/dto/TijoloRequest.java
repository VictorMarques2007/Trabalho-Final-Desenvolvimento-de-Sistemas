package com.victor.obra.dto;

import java.util.List;
import com.victor.obra.model.Parede;

public class TijoloRequest {

    private List<Parede> paredes;
    private double alturaTijolo;
    private double larguraTijolo;

    public List<Parede> getParedes() { return paredes; }
    public void setParedes(List<Parede> paredes) { this.paredes = paredes; }

    public double getAlturaTijolo() { return alturaTijolo; }
    public void setAlturaTijolo(double alturaTijolo) { this.alturaTijolo = alturaTijolo; }

    public double getLarguraTijolo() { return larguraTijolo; }
    public void setLarguraTijolo(double larguraTijolo) { this.larguraTijolo = larguraTijolo; }
}