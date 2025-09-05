/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import classes.Feriado;
import factory.FactoryConnector;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author igore
 */
public class FeriadoDao {

    public void create(Feriado feriado) throws SQLException {
        String sql = "INSERT INTO feriados (data, descricao, tipo) VALUES (?, ?, ?)";
        try (Connection con = FactoryConnector.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(feriado.getData()));
            stmt.setString(2, feriado.getDescricao());
            stmt.setString(3, feriado.getTipo());
            stmt.executeUpdate();
        }
    }

    public List<Feriado> readAll() throws SQLException {
        List<Feriado> feriados = new ArrayList<>();
        String sql = "SELECT * FROM feriados ORDER BY data";

        try (Connection con = FactoryConnector.getConnection(); PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                LocalDate data = rs.getDate("data").toLocalDate();
                String descricao = rs.getString("descricao");
                String tipo = rs.getString("tipo");
                feriados.add(new Feriado(id, data, descricao, tipo));
            }
        }
        return feriados;
    }

    public void update(Feriado feriado) throws SQLException {
        String sql = "UPDATE feriados SET data = ?, descricao = ?, tipo = ? WHERE id = ?";
        try (Connection con = FactoryConnector.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(feriado.getData()));
            stmt.setString(2, feriado.getDescricao());
            stmt.setString(3, feriado.getTipo());
            stmt.setInt(4, feriado.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM feriados WHERE id = ?";
        try (Connection con = FactoryConnector.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
