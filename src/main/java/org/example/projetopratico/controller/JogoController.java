package org.example.projetopratico.controller;

import jakarta.validation.Valid;
import org.example.projetopratico.model.Jogo;
import org.example.projetopratico.service.JogoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projetoPratico")
public class JogoController {

    private final JogoService service;

    public JogoController(JogoService service){
        this.service = service;
    }

    @GetMapping
    public List<Jogo> listar(){
        return service.listar();
    }

    @PostMapping
    public Jogo salvar(@RequestBody @Valid Jogo jogo){
        return service.cadastrar(jogo);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id){
        service.remover(id);
    }

    @GetMapping("/{id}")
    public Jogo buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Jogo> buscarPorNome(@RequestParam String nome){
        return service.buscarPorNome(nome);
    }

    @PutMapping("/{id}")
    public Jogo atualizar(@PathVariable Long id, @RequestBody @Valid Jogo jogo){
        return service.atualizar(id, jogo);
    }

}

