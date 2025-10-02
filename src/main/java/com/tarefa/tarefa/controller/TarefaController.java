package com.tarefa.tarefa.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tarefa.tarefa.model.Tarefa;
import com.tarefa.tarefa.service.TarefaService;




@Controller
public class TarefaController {
    
     private TarefaService service;

    public TarefaController(TarefaService service){
        this.service = service;
    } 

   @GetMapping("/tarefas")
   public String mostrarTarefas(Model model){
    model.addAttribute("tarefa" , new Tarefa());
    model.addAttribute("listaTarefas", service.findAll());
    return "tarefas";
   } 

     // POST -> recebe os dados do formulário e salva no banco
   @PostMapping("/tarefas")
    public String criarTarefa(@ModelAttribute Tarefa tarefa){
        tarefa.setCompletado(false); // garante que começa como não concluída
        service.save(tarefa); // salva no banco
        return "redirect:/tarefas"; // redireciona para recarregar a lista
    }

    // DELETE -> remove uma tarefa pelo ID
    @GetMapping("/tarefas/deletar/{id}")
    public String deletarTarefa(@PathVariable Long id){
        service.deleteById(id);
        return "redirect:/tarefas";
    }


}


