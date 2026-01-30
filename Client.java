/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ws1;

/**
 *
 * @author ideal
 */
public class Client {
    private int numClient;
    private String nomPrenom;
    private String Email;
    private String raisonSocial;
    private String rc;
    private String artImp;

    public Client(int numClient, String nomPrenom, String raisonSocial, String rc, String artImp) {
        this.numClient = numClient;
        this.nomPrenom = nomPrenom;
        this.raisonSocial = raisonSocial;
        this.rc = rc;
        this.artImp = artImp;
    }

    // Getters et Setters
    public int getNumClient() { return numClient; }
    public void setNumClient(int numClient) { this.numClient = numClient; }
    public String getNomPrenom() { return nomPrenom; }
    public void setNomPrenom(String nomPrenom) { this.nomPrenom = nomPrenom; }
    public String getRaisonSocial() { return raisonSocial; }
    public void setRaisonSocial(String raisonSocial) { this.raisonSocial = raisonSocial; }
    public String getRc() { return rc; }
    public void setRc(String rc) { this.rc = rc; }
    public String getArtImp() { return artImp; }
    public void setArtImp(String artImp) { this.artImp = artImp; }
    
}
