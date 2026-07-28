package com.mandrade.to_do_list.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mandrade.to_do_list.Model.entities.Tarefa;
import com.mandrade.to_do_list.Service.TarefaService;


@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private final TarefaService tarefaService;
    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa){
        return tarefaService.criarTarefa(tarefa.getNome(), tarefa.getDescricao(), tarefa.getPrioridade());
    }
    
    @GetMapping
    public List<Tarefa> listarTarefas(){

        return tarefaService.listarTarefas();
    }

    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable int id){
       tarefaService.deletarTarefa(id);
    }

    @PutMapping
    public Tarefa editarTarefa(@RequestBody Tarefa tarefa){
        return tarefaService.editarTarefa(tarefa.getId(),tarefa.getNome(),tarefa.getDescricao(),tarefa.getPrioridade() );
    }

    @PutMapping("/{id}/finalizar")
    public Tarefa finalizarTarefa(@PathVariable int id){
        return tarefaService.finalizarTarefa(id);
    }
}

