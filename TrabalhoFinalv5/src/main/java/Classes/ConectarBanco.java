/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import main.br.trabalhofinal.guiPrincipal;

/**
 *
 * @author leand
 */
public class ConectarBanco {
    private String driverDB = "com.mysql.cj.jdbc.Driver";
    private String usuario = "trabalho_museu";
    private String senha = "";
    private String url = "jdbc:mysql://museu-rafaelmelom-museu.b.aivencloud.com:13146/museu?useSSL=false";
    private static Connection con;
    private Statement stm;
    private ResultSet res;
    
    private static int conStatus = 0; // 0 - não conectado, 1 - conectado

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }

    public Statement getStm() {
        return stm;
    }

    public void setStm(Statement stm) {
        this.stm = stm;
    }

    public ResultSet getRes() {
        return res;
    }

    public void setRes(ResultSet res) {
        this.res = res;
    }
    
    public Connection conectar(){
        if (conStatus == 1) {
            return con;
        }
        
        try {
            Class.forName(driverDB);
            con = DriverManager.getConnection(url,usuario,senha);
            JOptionPane.showMessageDialog(null, "Banco conectado com sucesso!");
            conStatus = 1;
            
            return con;
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Erro de classe");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro no banco");
        } 
        return null;
    }
}
