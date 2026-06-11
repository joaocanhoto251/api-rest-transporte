package com.biolab.api_rest.controllers;

import com.biolab.api_rest.entities.Transporte;
import com.biolab.api_rest.repositories.TransporteRepository;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transportes")
public class TransporteController {

    private final TransporteRepository transporteRepository;

    public TransporteController(TransporteRepository transporteRepository) {this.transporteRepository = transporteRepository;}

    @PostMapping
    public String criarTransporte(@RequestBody Transporte transporte){
        Transporte t = new Transporte(transporte.getId(), transporte.getNome(), transporte.getTipo(), transporte.getCapacidade(), transporte.getValor());
        transporteRepository.save(t);
        return "Transporte salvo com sucesso";
    }

    @PostMapping(value = "/teste")
    public Transporte criarTransporte1(@RequestBody Transporte transporte){
        Transporte t = new Transporte(transporte.getId(), transporte.getNome(), transporte.getTipo(), transporte.getCapacidade(), transporte.getValor()
        );
        transporteRepository.save(t);
        return t;
    }

    @GetMapping
    public List<Transporte> mostrarTransporte(){
        return transporteRepository.findAll();
    }

    @DeleteMapping(value = "/{id}")
    public String deletarTransporte(@PathVariable long id) {
        Transporte transporte = transporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transporte não encontrado"));

        transporteRepository.deleteById(transporte.getId());
        return "Transporte foi deletado com sucesso";
    }

    @PutMapping(value = "/{id}")
    public Transporte alterarTransporte(@PathVariable long id, @RequestBody Transporte tAtualizado){
        Transporte transporte = transporteRepository.findById(id).orElseThrow(() -> new RuntimeException("Transporte nao encontrado"));
        transporte.setNome(tAtualizado.getNome());
        transporte.setCapacidade(tAtualizado.getCapacidade());
        transporte.setValor(tAtualizado.getValor());
        return transporteRepository.save(transporte);



    }
}

