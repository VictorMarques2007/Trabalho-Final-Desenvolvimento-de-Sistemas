package com.victor.obra.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParedeTest {

    @Test
    void areaLiquidaSemAberturasEIgualAreaBruta() {
        Parede parede = new Parede();
        parede.setComprimento(4);
        parede.setAltura(3);

        assertEquals(12.0, parede.areaLiquida(), 0.0001);
    }

    @Test
    void areaLiquidaDescontaPortaEJanela() {
        Parede parede = new Parede();
        parede.setComprimento(4);
        parede.setAltura(3);
        parede.setTemPorta(true);
        parede.setAlturaPorta(2.0);
        parede.setLarguraPorta(0.8);
        parede.setTemJanela(true);
        parede.setAlturaJanela(1.0);
        parede.setLarguraJanela(1.0);

        // 12 - (2*0.8) - (1*1) = 12 - 1.6 - 1 = 9.4
        assertEquals(9.4, parede.areaLiquida(), 0.0001);
    }
}
