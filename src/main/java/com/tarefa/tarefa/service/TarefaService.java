package com.tarefa.tarefa.service;

import java.util.List;

import java.util.Optional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.tarefa.tarefa.model.Tarefa;
import com.tarefa.tarefa.model.TipoTarefa;
import com.tarefa.tarefa.repository.TarefaRepository;



@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService( TarefaRepository repository){
        this.repository = repository;
    }

    public List<Tarefa> findAll(){return repository.findAll();}

    public Optional<Tarefa> findById(Long Id){return repository.findById(Id);}

    public Tarefa save(Tarefa tarefa) { return repository.save(tarefa);}

    public void deleteById(Long Id){repository.deleteById(Id);}
    
  

    @Scheduled(cron = "0 0 0 * * ?")
    public void resetDiaria(){
        List<Tarefa> diarias = repository.findByTipo(TipoTarefa.DIARIA);
        diarias.forEach(tarefa -> {tarefa.setCompletado(false); 
         repository.save(tarefa); });
       
    }

    @Scheduled(cron = "0 0 0 ? * MON")
    public void resetSemanal(){
       List<Tarefa> semanais = repository.findByTipo(TipoTarefa.SEMANAL);
       semanais.forEach(tarefa -> {tarefa.setCompletado(false);
        repository.save(tarefa); });
    }

    public void resetNormal(Tarefa tarefa){
        repository.delete(tarefa);
       
    }


}
