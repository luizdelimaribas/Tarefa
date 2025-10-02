package com.tarefa.tarefa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tarefa.tarefa.model.Tarefa;
import com.tarefa.tarefa.model.TipoTarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

    List<Tarefa> findByCompletado(boolean completado);

    List<Tarefa> findByTipo(TipoTarefa tipo);

} 
