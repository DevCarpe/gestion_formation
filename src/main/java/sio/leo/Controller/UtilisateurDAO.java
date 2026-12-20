/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Controller;

import sio.leo.Modele.Utilisateur;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author coulon
 */
@ApplicationScoped
public class UtilisateurDAO {
    
    @PersistenceContext(unitName = "DSGestionFormation")
    private EntityManager em;
    
    public void InsertUser(Utilisateur user){
        
        try{
           em.persist(user); 
        }catch(Exception e){
            e.printStackTrace();
            throw e;
        }
        
    }
}
