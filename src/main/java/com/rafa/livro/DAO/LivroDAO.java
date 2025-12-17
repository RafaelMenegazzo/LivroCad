/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.livro.DAO;

import com.rafa.livro.model.Distribuidora;
import com.rafa.livro.model.Livro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rafael
 */
public class LivroDAO {
    
    public static LivroDAO livroDAO = null;
    
    
    public void inserir(Livro livro){
        
        EntityManager em = Em.emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(livro);
        em.getTransaction().commit();        
        
        em.close();
        
    }
    
    
     public List<Livro> listar(){
        
        EntityManager em = Em.emf.createEntityManager();
        
        try{
           
            TypedQuery<Livro> query = em.createQuery("SELECT l FROM Livro l", Livro.class);
            
            return query.getResultList();
        
        }catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
            
            
        }
        
    }
    
    
    public static LivroDAO getInstance(){
        if(livroDAO == null) livroDAO = new LivroDAO();
        
        return livroDAO;
    }
    
    
    
    
   
    
}
