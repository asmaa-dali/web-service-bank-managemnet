/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ws1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Date;

public class GestionBanque {
    private Connection conn;
    
    public GestionBanque() {
        this.conn = ConnexionBD.getConnection();
    }
        
    public void ajoutClient(String nomPrenom, String email, String raisonSocial, String rc, String artImp) {
        String sql = "INSERT INTO Client(NomPrenom, Email, RaisonSocial, RC, ArtImp) VALUES(?,?,?,?,?)";
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nomPrenom);
            ps.setString(2, email);
            ps.setString(3, raisonSocial);
            ps.setString(4, rc);
            ps.setString(5, artImp);

            ps.executeUpdate();
            System.out.println("Client ajouté avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de l'ajout du client : " + e.getMessage());
        }
    }
    
    public void modifClient(int numClient, String nomPrenom, String email, String raisonSocial, String rc, String artImp) {
    String sql = "UPDATE Client SET NomPrenom=?, Email=?, RaisonSocial=?, RC=?, ArtImp=? WHERE NumClient=?";
    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nomPrenom);
        ps.setString(2, email);
        ps.setString(3, raisonSocial);
        ps.setString(4, rc);
        ps.setString(5, artImp);
        ps.setInt(6, numClient);

        ps.executeUpdate();
        System.out.println("Client modifié avec succès !");
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("Erreur lors de la modification du client : " + e.getMessage());
    }
}
    
    public void ajoutBanque(String nomBanque, String adresse) {
        String sql = "INSERT INTO Banque (NomBanque, Adresse) VALUES(?,?)";
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nomBanque);
            ps.setString(2, adresse);
            ps.executeUpdate();
            System.out.println("Banque ajoutée avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de l'ajout d'une banque : " + e.getMessage());
        }
    }

    public void modifBanque(int numBanque, String nomBanque, String adresse) {
        String sql = "UPDATE Banque SET NomBanque=?, Adresse=? WHERE NumBanque=?";
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nomBanque);
            ps.setString(2, adresse);
            ps.setInt(3, numBanque);

            ps.executeUpdate();
            System.out.println("Banque modifiée avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la modification d'une banque : " + e.getMessage());
        }
    }

     
     
     
    public DefaultTableModel afficherComptes(int numBanque) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Num Compte", "Nom Client", "Nom Banque"}, 0);
        String query = "SELECT a.NumCompte, c.NomPrenom, b.NomBanque " +
                       "FROM Adherant a " +
                       "JOIN Client c ON a.NumClient = c.NumClient " +
                       "JOIN Banque b ON a.NumBanque = b.NumBanque " +
                       "WHERE a.NumBanque = ?";

        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, numBanque);
            System.out.println("Requête SQL exécutée : " + stmt);
            try (ResultSet rs = stmt.executeQuery()) {
                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    System.out.println("Donnée récupérée : " + rs.getInt("NumCompte") + " - " + rs.getString("NomPrenom") + " - " + rs.getString("NomBanque"));
                    model.addRow(new Object[]{
                        rs.getInt("NumCompte"),
                        rs.getString("NomPrenom"),
                        rs.getString("NomBanque")
                    });
                }
               if (!hasData) {
                System.out.println("⚠ Aucune donnée trouvée !");
            } 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de l'affichage des comptes : " + e.getMessage());
        }

        return model;
    }
    
    
  
    public DefaultTableModel afficherCredits(int numClient, java.sql.Date dateDebut, java.sql.Date dateFin) {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Crédit"}, 0);
    String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?)"+ "AND DateOp BETWEEN ? AND ?" +" AND Credit > 0";

    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setInt(1, numClient);
        //stmt.setDate(2, dateOp);
        stmt.setDate(2, dateDebut);
        stmt.setDate(3, dateFin);

        System.out.println("Exécution de la requête : " + stmt);

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("NumOp"),
                    rs.getInt("NumBanque"),
                    rs.getInt("NumCompte"),
                    rs.getDate("DateOp"),
                    rs.getString("NumCheque"),
                    rs.getString("LibelleCheque"),
                    rs.getDouble("Credit")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("Erreur SQL : " + e.getMessage());
    }

    return model;
}

 
    public DefaultTableModel afficherDebits(int numClient, java.sql.Date dateDebut, java.sql.Date dateFin) {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Débit"}, 0);
    String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?) "+ "AND DateOp BETWEEN ? AND ?" +"AND Debit > 0";

    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {
        stmt.setInt(1, numClient);
        stmt.setDate(2, dateDebut);
        stmt.setDate(3, dateFin);

        System.out.println("Exécution de la requête : " + stmt);

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("NumOp"),
                    rs.getInt("NumBanque"),
                    rs.getInt("NumCompte"),
                    rs.getDate("DateOp"),
                    rs.getString("NumCheque"),
                    rs.getString("LibelleCheque"),
                    rs.getDouble("Debit")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("Erreur SQL : " + e.getMessage());
    }

    return model;
}

















 
    /*
    public DefaultTableModel afficherCredits(int numClient) {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Crédit"}, 0);
    String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?) AND Credit > 0";

    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setInt(1, numClient);

        System.out.println("Exécution de la requête : " + stmt);

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("NumOp"),
                    rs.getInt("NumBanque"),
                    rs.getInt("NumCompte"),
                    rs.getDate("DateOp"),
                    rs.getString("NumCheque"),
                    rs.getString("LibelleCheque"),
                    rs.getDouble("Credit")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("❌ Erreur SQL : " + e.getMessage());
    }

    return model;
}
*/
  /*
    public DefaultTableModel afficherDebits(int numClient) {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Débit"}, 0);
    String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?) AND Debit > 0";

    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {
        stmt.setInt(1, numClient);

        System.out.println("Exécution de la requête : " + stmt);

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("NumOp"),
                    rs.getInt("NumBanque"),
                    rs.getInt("NumCompte"),
                    rs.getDate("DateOp"),
                    rs.getString("NumCheque"),
                    rs.getString("LibelleCheque"),
                    rs.getDouble("Debit")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("❌ Erreur SQL : " + e.getMessage());
    }

    return model;
}

    
    
    
    */
    



    /*
     public DefaultTableModel afficherCredits(int numCompte) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Crédit"}, 0);
        String query = "SELECT * FROM OpBancaire WHERE NumCompte = ? AND Credit > 0";

        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, numCompte);
            System.out.println("Exécution de la requête : " + stmt);

            try (ResultSet rs = stmt.executeQuery()) {
                boolean hasData = false;
                while (rs.next()) {
                     double credit = rs.getDouble("Credit");
                if (credit > 0.0) {
                    hasData = true;
                    model.addRow(new Object[]{
                        rs.getInt("NumOp"),
                        rs.getInt("NumBanque"),
                        rs.getInt("NumCompte"),
                        rs.getDate("DateOp"),
                        rs.getString("NumCheque"),
                        rs.getString("LibelleCheque"),
                        rs.getDouble("Credit")
                    });
                }
                }
                if (!hasData) {
                    System.out.println("⚠ Aucun crédit trouvé pour ce compte !");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("❌ Erreur SQL : " + e.getMessage());
        }

        return model;
    }
    
    
    
    public DefaultTableModel afficherDebits(int numCompte) {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Num Op", "Num Banque", "Num Compte", "Date Op", "Num Chèque", "Libellé Chèque", "Débit"}, 0);
    String query = "SELECT * FROM OpBancaire WHERE NumCompte = ? AND Debit > 0";

    try (Connection con = ConnexionBD.getConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setInt(1, numCompte);
        System.out.println("Exécution de la requête : " + stmt);

        try (ResultSet rs = stmt.executeQuery()) {
            boolean hasData = false;
            while (rs.next()) {
                double debit = rs.getDouble("Debit");
                System.out.println("🔍 Débit récupéré : " + debit);
                if (debit > 0.0) {
                hasData = true;
                model.addRow(new Object[]{
                    rs.getInt("NumOp"),
                    rs.getInt("NumBanque"),
                    rs.getInt("NumCompte"),
                    rs.getDate("DateOp"),
                    rs.getString("NumCheque"),
                    rs.getString("LibelleCheque"),
                    rs.getDouble("Debit")
                });
            }
            }
            if (!hasData) {
                System.out.println("⚠️ Aucun débit trouvé pour le compte " + numCompte);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("❌ Erreur SQL : " + e.getMessage());
    }

    return model;
}

     
     */
     
    
    
    
    
    
    /*
    
    public java.sql.ResultSet afficherCredits(int numClient, String dateOp) {
        String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?) AND DateOp=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, numClient);
            stmt.setString(2, dateOp);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
  
    public ResultSet afficherDebits(int numClient, String dateOp) {
        String query = "SELECT * FROM OpBancaire WHERE NumCompte IN (SELECT NumCompte FROM Adherant WHERE NumClient=?) AND DateOp=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, numClient);
            stmt.setString(2, dateOp);
            return (ResultSet) stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
     */ 
    
}
    
