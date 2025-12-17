/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.livro.DAO;

import com.rafa.livro.model.Distribuidora;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rafael
 */
public class DistribuidoraDAO {
    
    
    public static DistribuidoraDAO dist = null;
    
    
    public List<Distribuidora> listar(){
        
        EntityManager em = Em.emf.createEntityManager();
        
        try{
            
            
            TypedQuery<Distribuidora> query = em.createQuery("SELECT d FROM Distribuidora d", Distribuidora.class);
            
            return query.getResultList();
        
        }catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
            
            
        }
        
    }
    
     public Distribuidora retDist(Integer id){
            
            try{
                
                EntityManager em = Em.emf.createEntityManager();
                Query query = em.createQuery("SELECT e FROM Distribuidora e WHERE e.idDistribuidora = :id", Distribuidora.class);
                
                query.setParameter("id", id);
                        
                Distribuidora emp = (Distribuidora) query.getSingleResult();
                
                return emp;
            
            } catch(NoResultException ex){
                return null;
        }
    }
    
    public static DistribuidoraDAO getInstance(){
        if(dist == null) dist = new DistribuidoraDAO();
        
        return dist;
    }
    
}
