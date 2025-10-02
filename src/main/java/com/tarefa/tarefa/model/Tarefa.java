package com.tarefa.tarefa.model;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tarefa {
    
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private long id;

 private String descricao;

 private boolean completado;

 @Enumerated(EnumType.STRING)
 private TipoTarefa tipo;

}
