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
import model.Cliente;
import model.Mecanico;
import model.Pessoa;

/**
 *
 * @author Usuario
 */
public class PessoaDAO {

    public void inserir(Pessoa p) throws SQLException {
        String sql = "INSERT INTO pessoas (nome, cpf, telefone, tipo, endereco, especialidade) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getCpf());
        stmt.setString(3, p.getTelefone());

        if (p instanceof Cliente) {
            stmt.setString(4, "CLIENTE");
            stmt.setString(5, ((Cliente) p).getEndereco());
            stmt.setString(6, null);
        } else {
            stmt.setString(4, "MECANICO");
            stmt.setString(5, null);
            stmt.setString(6, ((Mecanico) p).getEspecialidade());
        }

        stmt.executeUpdate();
        stmt.close();
        con.close();
    }

    public List<Pessoa> listar(String busca) throws SQLException {
        List<Pessoa> lista = new ArrayList<>();
        String sql = "SELECT * FROM pessoas WHERE nome LIKE ? OR cpf LIKE ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, "%" + busca + "%");
        stmt.setString(2, "%" + busca + "%");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            if (rs.getString("tipo").equals("CLIENTE")) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setEndereco(rs.getString("endereco"));
                lista.add(c);
            } else {
                Mecanico m = new Mecanico();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setCpf(rs.getString("cpf"));
                m.setTelefone(rs.getString("telefone"));
                m.setEspecialidade(rs.getString("especialidade"));
                lista.add(m);
            }
        }

        rs.close();
        stmt.close();
        con.close();
        return lista;
    }

    public void atualizar(Pessoa p) throws SQLException {
        String sql = "UPDATE pessoas SET nome = ?, cpf = ?, telefone = ?, tipo = ?, endereco = ?, especialidade = ? WHERE id = ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getCpf());
        stmt.setString(3, p.getTelefone());

        if (p instanceof Cliente) {
            stmt.setString(4, "CLIENTE");
            stmt.setString(5, ((Cliente) p).getEndereco());
            stmt.setString(6, null);
        } else {
            stmt.setString(4, "MECANICO");
            stmt.setString(5, null);
            stmt.setString(6, ((Mecanico) p).getEspecialidade());
        }

        stmt.setInt(7, p.getId());
        stmt.executeUpdate();
        stmt.close();
        con.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM pessoas WHERE id = ?";
        Connection con = new Conexao().conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
        con.close();
    }
}
