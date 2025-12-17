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
@Table(name="Livro")
public class Livro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "idLivro")
    private Integer id;
    
    @Column(name = "nomeLivro")
    private String nome;
    @Column(name = "genLivro")
    private String genero;
    
    @ManyToOne
    @JoinColumn(name = "idDistribuidora")
    private Distribuidora dist;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Distribuidora getDist() {
        return dist;
    }

    public void setDist(Distribuidora dist) {
        this.dist = dist;
    }
    
    
    
}
