package org.example.projetopratico.service;

import org.example.projetopratico.model.Jogo;
import org.example.projetopratico.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository repository;

    public JogoService(JogoRepository repository){
        this.repository = repository;
    }

    public List<Jogo> listar(){
        return repository.findAll();
    }

    public Jogo cadastrar(Jogo jogo){
        return repository.save(jogo);
    }

    public void remover(Long id){
        repository.deleteById(id);
    }

    public Jogo buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
    }

    public List<Jogo> buscarPorNome(String nome){
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Jogo atualizar(Long id, Jogo jogo){
        buscarPorId(id);
        jogo.setId(id);
        return repository.save(jogo);
    }
}
