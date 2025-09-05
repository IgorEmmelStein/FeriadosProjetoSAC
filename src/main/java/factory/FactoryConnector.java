/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FactoryConnector {

    public static Connection getConnection() throws SQLException {
        final String strConexao = "jdbc:mysql://localhost:3306/exercicioSac";
        final String usuario = "root";
        final String senha = "";
        return DriverManager.getConnection(strConexao, usuario, senha);
    }
}