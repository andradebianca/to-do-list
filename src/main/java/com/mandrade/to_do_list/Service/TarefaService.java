package com.mandrade.to_do_list.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.mandrade.to_do_list.Model.entities.Prioridade;
import com.mandrade.to_do_list.Model.entities.Tarefa;
import com.mandrade.to_do_list.Model.repository.TarefaRepository;

@Service
public class TarefaService {
    private final TarefaRepository tarefaRepository;
    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa criarTarefa (String nome, String descricao, Prioridade prioridade){
    Tarefa tarefa = new Tarefa(nome, descricao, prioridade);
    tarefa.setNome(nome);
    tarefa.setDescricao(descricao);
    tarefa.setPrioridade(prioridade);
    return tarefaRepository.save(tarefa);
    }
    
    public void deletarTarefa(int id){
        tarefaRepository.deleteById(id);
    }

    public List<Tarefa> listarTarefas(){
        return tarefaRepository.findAll();
    }

    public Tarefa editarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
       Tarefa tarefa = tarefaRepository.findById(id).orElseThrow();
        tarefa.setNome(nome);
        tarefa.setDescricao(descricao);
        tarefa.setPrioridade(prioridade);

        return tarefaRepository.save(tarefa);
    }   

    public Tarefa finalizarTarefa(int id){
        Tarefa tarefa = tarefaRepository.findById(id).orElseThrow();
        tarefa.setRealizado(true);
        return tarefaRepository.save(tarefa);
    }
}


