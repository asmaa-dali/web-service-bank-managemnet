/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ws1;

/**
 *
 * @author ideal
 */
public class OpBancaire {
    private int numOp;
    private int numBanque;
    private int numCompte;
    private String dateOp;  /* date*/
    private String numCheque;
    private String libelleCheque;
    private double debit;
    private double credit;

    public OpBancaire(int numOp, int numBanque, int numCompte, String dateOp, String numCheque, String libelleCheque, double debit, double credit) {
        this.numOp = numOp;
        this.numBanque = numBanque;
        this.numCompte = numCompte;
        this.dateOp = dateOp;
        this.numCheque = numCheque;
        this.libelleCheque = libelleCheque;
        this.debit = debit;
        this.credit = credit;
    }

    // Getters et Setters
    public int getNumOp() { return numOp; }
    public void setNumOp(int numOp) { this.numOp = numOp; }
    public int getNumBanque() { return numBanque; }
    public void setNumBanque(int numBanque) { this.numBanque = numBanque; }
    public int getNumCompte() { return numCompte; }
    public void setNumCompte(int numCompte) { this.numCompte = numCompte; }
    public String getDateOp() { return dateOp; }
    public void setDateOp(String dateOp) { this.dateOp = dateOp; }
    public String getNumCheque() { return numCheque; }
    public void setNumCheque(String numCheque) { this.numCheque = numCheque; }
    public String getLibelleCheque() { return libelleCheque; }
    public void setLibelleCheque(String libelleCheque) { this.libelleCheque = libelleCheque; }
    public double getDebit() { return debit; }
    public void setDebit(double debit) { this.debit = debit; }
    public double getCredit() { return credit; }
    public void setCredit(double credit) { this.credit = credit; }
}
