/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Modele;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author coulon
 */
public class Stage {
        //intitule formateurs, stagiaires, duree
    private int id;
    private String intitule;
    
    private ArrayList<Formateur> formateurs;
    private Stagiaire stagiaire;
    private int nbPlace;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNbPlace() {
        return nbPlace;
    }

    public void setNbPlace(int nbPlace) {
        this.nbPlace = nbPlace;
    }

    public double getTarifCpf() {
        return tarifCpf;
    }

    public void setTarifCpf(double tarifCpf) {
        this.tarifCpf = tarifCpf;
    }

    public double getTarifindividuel() {
        return tarifindividuel;
    }

    public void setTarifindividuel(double tarifindividuel) {
        this.tarifindividuel = tarifindividuel;
    }
    private double tarifCpf;
    private double tarifindividuel;
    private Date dateDebut;
    private Date dateFin;

    public Stage(String intitule, Stagiaire stagiaire, Date dateDebut, Date dateFin) {
        this.intitule = intitule;
        this.stagiaire = stagiaire;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }
    
    

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public ArrayList<Formateur> getFormateurs() {
        return formateurs;
    }

    public void setFormateurs(ArrayList<Formateur> formateurs) {
        this.formateurs = formateurs;
    }

    public Stagiaire getStagiaire() {
        return stagiaire;
    }

    public void setStagiaire(Stagiaire stagiaire) {
        this.stagiaire = stagiaire;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }
    
    
    
}
