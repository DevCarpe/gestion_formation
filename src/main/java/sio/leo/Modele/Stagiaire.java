/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Modele;



/**
 *
 * @author coulon
 */
public class Stagiaire extends Utilisateur{
    

    private String niveau;
    private String cpf;

    public Stagiaire(String nom, String prenom, String email, String telephone, String niveau, String cpf) {
        super(nom, prenom, email, telephone);
        this.niveau = niveau;
        this.cpf = cpf;
    }


    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    
}
