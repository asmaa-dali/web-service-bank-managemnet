/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ws1;

/**
 *
 * @author ideal
 */
public class Adherant {
    private int numCompte;
    private int numBanque;
    private int numClient;

    public Adherant(int numCompte, int numBanque, int numClient) {
        this.numCompte = numCompte;
        this.numBanque = numBanque;
        this.numClient = numClient;
    }

    // Getters et Setters
    public int getNumCompte() { return numCompte; }
    public void setNumCompte(int numCompte) { this.numCompte = numCompte; }
    public int getNumBanque() { return numBanque; }
    public void setNumBanque(int numBanque) { this.numBanque = numBanque; }
    public int getNumClient() { return numClient; }
    public void setNumClient(int numClient) { this.numClient = numClient; }
}
