/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ws1;

/**
 *
 * @author ideal
 */
public class Banque {
    private int numBanque;
    private String nomBanque;
    private String adresse;

    public Banque(int numBanque, String nomBanque, String adresse) {
        this.numBanque = numBanque;
        this.nomBanque = nomBanque;
        this.adresse = adresse;
    }

    // Getters et Setters
    public int getNumBanque() { return numBanque; }
    public void setNumBanque(int numBanque) { this.numBanque = numBanque; }
    public String getNomBanque() { return nomBanque; }
    public void setNomBanque(String nomBanque) { this.nomBanque = nomBanque; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}
