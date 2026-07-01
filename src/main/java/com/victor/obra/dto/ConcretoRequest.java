package com.victor.obra.dto;

import java.util.List;
import com.victor.obra.model.Parede;

public class ConcretoRequest {

    private List<Parede> paredes;
    private double alturaViga;

    public List<Parede> getParedes() { return paredes; }
    public void setParedes(List<Parede> paredes) { this.paredes = paredes; }

    public double getAlturaViga() { return alturaViga; }
    public void setAlturaViga(double alturaViga) { this.alturaViga = alturaViga; }
}