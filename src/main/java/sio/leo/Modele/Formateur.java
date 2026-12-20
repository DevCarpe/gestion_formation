/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Modele;

/**
 *
 * @author coulon
 */
public class Formateur extends Utilisateur{
    

    private String experience;

    public Formateur(String nom, String prenom, String email, String telephone, String experience) {
        super(nom, prenom, email, telephone);
        this.experience = experience;
    }


    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }
    
    
}
