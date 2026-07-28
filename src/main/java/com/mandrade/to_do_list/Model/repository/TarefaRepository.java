package com.mandrade.to_do_list.Model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mandrade.to_do_list.Model.entities.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {
    
}
