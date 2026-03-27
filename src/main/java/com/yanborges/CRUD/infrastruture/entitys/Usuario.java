package com.yanborges.CRUD.infrastruture.entitys;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "usuario")
public class Usuario {

    //Criação do id unico automatico
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    //Coluna de nome email sendo unico
    @Column(name ="email", unique = true)
    private  String email;

    //Coluna de nome
    @Column(name = "nome")
    private String nome;
}
