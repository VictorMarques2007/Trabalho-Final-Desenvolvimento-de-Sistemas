package com.victor.obra.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.victor.obra.dto.*;
import com.victor.obra.model.Orcamento;
import com.victor.obra.service.ObraService;

import java.util.List;

@RestController
@RequestMapping("/obra")
public class ObraController {

    private final ObraService service;

    public ObraController(ObraService service) {
        this.service = service;
    }

    @PostMapping("/concreto")
    public double concreto(@RequestBody ConcretoRequest req) {
        return service.calcularVolumeConcreto(
                req.getParedes(),
                req.getAlturaViga()
        );
    }

    @PostMapping("/tijolos")
    public int tijolos(@RequestBody TijoloRequest req) {
        return service.calcularTijolos(
                req.getParedes(),
                req.getAlturaTijolo(),
                req.getLarguraTijolo()
        );
    }

    @GetMapping("/teste")
    public String teste() {
        return "API funcionando!";
    }

    @GetMapping("/teste-concreto")
    public double testeConcreto() {
        return service.calcularVolumeConcreto(
                java.util.List.of(new com.victor.obra.model.Parede() {{
                    setComprimento(5);
                    setEspessura(0.2);
                }}),
                0.3
        );
    }

    // ---- Etapa 1: submissao da planta e calculo do orcamento completo ----

    @PostMapping("/orcamento")
    public ResponseEntity<Orcamento> criarOrcamento(@RequestBody OrcamentoRequest req) {
        Orcamento criado = service.criarOrcamento(req);
        return ResponseEntity.ok(criado);
    }

    // Busca por numero do orcamento (id gerado pelo banco)
    @GetMapping("/orcamento/{numero}")
    public ResponseEntity<Orcamento> buscarPorNumero(@PathVariable Long numero) {
        return service.buscarPorNumero(numero)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Busca por nome do usuario que solicitou o orcamento
    @GetMapping("/orcamento/buscar")
    public List<Orcamento> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNomeUsuario(nome);
    }

    // Lista todos os orcamentos cadastrados
    @GetMapping("/orcamento")
    public List<Orcamento> listarTodos() {
        return service.listarTodos();
    }
}
