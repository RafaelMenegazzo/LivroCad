/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.livro.model;

import jakarta.persistence.*;

/**
 *
 * @author rafael
 */
@Entity
@Table(name = "Distribuidora")
public class Distribuidora {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "idDistribuidora")
    private Integer idDistribuidora;
    
    @Column(name = "nomeDist")
    private String nomeDist;

    public Integer getIdDistribuidora() {
        return idDistribuidora;
    }

    public void setIdDistribuidora(Integer idDistribuidora) {
        this.idDistribuidora = idDistribuidora;
    }

    public String getNomeDist() {
        return nomeDist;
    }

    public void setNomeDist(String nomeDist) {
        this.nomeDist = nomeDist;
    }
    
    
}
