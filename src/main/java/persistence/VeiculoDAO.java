/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Veiculo;

public class VeiculoDAO {

    public void salvar(Veiculo v) throws SQLException {
        String sql = "INSERT INTO veiculos (placa, modelo, marca, ano, status) VALUES (?, ?, ?, ?, ?)";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, v.getPlaca());
        stmt.setString(2, v.getModelo());
        stmt.setString(3, v.getMarca());
        stmt.setInt(4, v.getAno());
        stmt.setString(5, v.getStatus());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public List<Veiculo> listar() throws SQLException {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculos";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Veiculo v = new Veiculo();
            v.setId(rs.getInt("id"));
            v.setPlaca(rs.getString("placa"));
            v.setModelo(rs.getString("modelo"));
            v.setMarca(rs.getString("marca"));
            v.setAno(rs.getInt("ano"));
            v.setStatus(rs.getString("status"));
            lista.add(v);
        }

        rs.close();
        stmt.close();
        con.close();
        return lista;
    }
    public List<Veiculo> buscar(String texto) throws SQLException {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculos WHERE placa LIKE ? OR modelo LIKE ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, "%" + texto + "%");
        stmt.setString(2, "%" + texto + "%");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Veiculo v = new Veiculo();
            v.setId(rs.getInt("id"));
            v.setPlaca(rs.getString("placa"));
            v.setModelo(rs.getString("modelo"));
            v.setMarca(rs.getString("marca"));
            v.setAno(rs.getInt("ano"));
            v.setStatus(rs.getString("status"));
            lista.add(v);
        }

        rs.close();
        stmt.close();
        con.close();
        return lista;
    }

    public void atualizar(Veiculo v) throws SQLException {
        String sql = "UPDATE veiculos SET placa = ?, modelo = ?, marca = ?, ano = ? WHERE id = ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, v.getPlaca());
        stmt.setString(2, v.getModelo());
        stmt.setString(3, v.getMarca());
        stmt.setInt(4, v.getAno());
        stmt.setInt(5, v.getId());
        stmt.executeUpdate();
        stmt.close();
        con.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM veiculos WHERE id = ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
        con.close();
    }
}