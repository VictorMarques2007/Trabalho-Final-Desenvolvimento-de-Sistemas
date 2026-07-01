package com.victor.obra.service;

import org.springframework.stereotype.Service;
import com.victor.obra.dto.OrcamentoRequest;
import com.victor.obra.model.Orcamento;
import com.victor.obra.model.Parede;
import com.victor.obra.repository.OrcamentoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ObraService {

    private final OrcamentoRepository orcamentoRepository;

    public ObraService(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    public double calcularVolumeConcreto(List<Parede> paredes, double alturaViga) {
        double total = 0;

        for (Parede p : paredes) {
            total += p.getComprimento() * p.getEspessura() * alturaViga;
        }

        return total;
    }

    public int calcularTijolos(List<Parede> paredes, double alturaTijolo, double larguraTijolo) {
        double areaTotal = 0;

        for (Parede p : paredes) {
            areaTotal += p.areaLiquida();
        }

        double areaTijolo = alturaTijolo * larguraTijolo;

        return (int) Math.ceil(areaTotal / areaTijolo);
    }

    /**
     * Calcula e persiste um novo orcamento a partir da planta enviada pelo usuario (Etapa 1).
     * O numero do orcamento gerado e o id retornado pelo banco.
     */
    public Orcamento criarOrcamento(OrcamentoRequest req) {
        double volumeConcreto = calcularVolumeConcreto(req.getParedes(), req.getAlturaViga());
        int quantidadeTijolos = calcularTijolos(req.getParedes(), req.getAlturaTijolo(), req.getLarguraTijolo());

        Orcamento orcamento = new Orcamento();
        orcamento.setNomeUsuario(req.getNomeUsuario());
        orcamento.setAlturaViga(req.getAlturaViga());
        orcamento.setAlturaTijolo(req.getAlturaTijolo());
        orcamento.setLarguraTijolo(req.getLarguraTijolo());
        orcamento.setVolumeConcreto(volumeConcreto);
        orcamento.setQuantidadeTijolos(quantidadeTijolos);
        orcamento.adicionarParedes(req.getParedes());

        return orcamentoRepository.save(orcamento);
    }

    public Optional<Orcamento> buscarPorNumero(Long numero) {
        return orcamentoRepository.findById(numero);
    }

    public List<Orcamento> buscarPorNomeUsuario(String nomeUsuario) {
        return orcamentoRepository.findByNomeUsuarioContainingIgnoreCase(nomeUsuario);
    }

    public List<Orcamento> listarTodos() {
        return orcamentoRepository.findAll();
    }
}
