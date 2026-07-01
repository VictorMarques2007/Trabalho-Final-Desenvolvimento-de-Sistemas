package com.victor.obra.service;

import com.victor.obra.model.Parede;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes unitarios da logica de calculo (nao dependem de banco de dados).
 * Cobrem os metodos usados pelos endpoints /obra/concreto, /obra/tijolos e /obra/orcamento.
 */
class ObraServiceTest {

    // O repositorio nao e usado pelos metodos de calculo puro, entao pode ser nulo aqui.
    private final ObraService service = new ObraService(null);

    @Test
    void calculaVolumeDeConcretoParaUmaParedeSimples() {
        Parede parede = new Parede();
        parede.setComprimento(5);
        parede.setAltura(2.8);
        parede.setEspessura(0.2);

        double volume = service.calcularVolumeConcreto(List.of(parede), 0.3);

        // 5m (comprimento) * 0.2m (espessura) * 0.3m (altura da viga) = 0.3 m3
        assertEquals(0.3, volume, 0.0001);
    }

    @Test
    void calculaVolumeDeConcretoSomandoVariasParedes() {
        Parede p1 = new Parede();
        p1.setComprimento(4);
        p1.setEspessura(0.15);

        Parede p2 = new Parede();
        p2.setComprimento(6);
        p2.setEspessura(0.15);

        double volume = service.calcularVolumeConcreto(List.of(p1, p2), 0.3);

        // (4*0.15*0.3) + (6*0.15*0.3) = 0.18 + 0.27 = 0.45
        assertEquals(0.45, volume, 0.0001);
    }

    @Test
    void calculaQuantidadeDeTijolosDescontandoPortaEJanela() {
        Parede parede = new Parede();
        parede.setComprimento(5);
        parede.setAltura(2.8);
        parede.setTemPorta(true);
        parede.setAlturaPorta(2.1);
        parede.setLarguraPorta(0.8);
        parede.setTemJanela(true);
        parede.setAlturaJanela(1.2);
        parede.setLarguraJanela(1.2);

        // areaLiquida = (5*2.8) - (2.1*0.8) - (1.2*1.2) = 14 - 1.68 - 1.44 = 10.88
        int tijolos = service.calcularTijolos(List.of(parede), 0.19, 0.09);

        // areaTijolo = 0.19*0.09 = 0.0171 -> 10.88 / 0.0171 = 636.25 -> arredonda para cima = 637
        assertEquals(637, tijolos);
    }

    @Test
    void calculaTijolosParaParedeSemAberturas() {
        Parede parede = new Parede();
        parede.setComprimento(3);
        parede.setAltura(2.5);

        int tijolos = service.calcularTijolos(List.of(parede), 0.19, 0.09);

        // area = 7.5 ; areaTijolo = 0.0171 ; 7.5/0.0171 = 438.59 -> 439
        assertEquals(439, tijolos);
    }
}
