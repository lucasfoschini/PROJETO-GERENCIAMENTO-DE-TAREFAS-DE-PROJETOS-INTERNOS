package br.com.fatec.tarefas.controller;

import br.com.fatec.tarefas.model.Tarefa;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final List<Tarefa> listaTarefas= new ArrayList<>();

    @PostMapping
    public Tarefa adicionarTarefa(@RequestBody Tarefa tarefa) {
        listaTarefas.add(tarefa);
        return tarefa;
    }

    @GetMapping
    public List<Tarefa> listar(){
        return listaTarefas;
    }

    @GetMapping("/{indice}")
    public Tarefa buscarTarefa(@PathVariable int indice) {
        return listaTarefas.get(indice);
    }

    @PutMapping("/{indice}")
    public Tarefa atualizarTarefa(@PathVariable int indice, @RequestBody Tarefa TarefaAtualizado) {
        listaTarefas.set(indice, TarefaAtualizado);
        return listaTarefas.get(indice);
    }

    @DeleteMapping("/{indice}")
    public void removerTarefa(@PathVariable int indice) {
        listaTarefas.remove(indice);
    }



}