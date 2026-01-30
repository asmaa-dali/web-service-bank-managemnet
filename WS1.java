/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ws1;

import java.sql.Connection;


public class WS1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Connection con = ConnexionBD.getConnection();
        if (con != null) {
            System.out.println("Connexion établie avec succès !");
        } else {
            System.out.println("Échec de la connexion !");
        }
    }
    
}
