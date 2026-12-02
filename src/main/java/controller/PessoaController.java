/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.SQLException;
import java.util.List;
import model.Cliente;
import model.Mecanico;
import model.Pessoa;
import persistence.PessoaDAO;

/**
 *
 * @author Usuario
 */
public class PessoaController {

    private PessoaDAO dao = new PessoaDAO();

    public void salvar(String nome, String cpf, String telefone, String tipo, String detalhe) throws Exception {
        if (nome.trim().isEmpty() || cpf.trim().isEmpty() || telefone.trim().isEmpty() || detalhe.trim().isEmpty()) {
            throw new Exception("Preencha todos os campos!");
        }

        try {
            if (tipo.equals("CLIENTE")) {
                Cliente c = new Cliente();
                c.setNome(nome.trim());
                c.setCpf(cpf.trim());
                c.setTelefone(telefone.trim());
                c.setEndereco(detalhe.trim());
                dao.inserir(c);
            } else {
                Mecanico m = new Mecanico();
                m.setNome(nome.trim());
                m.setCpf(cpf.trim());
                m.setTelefone(telefone.trim());
                m.setEspecialidade(detalhe.trim());
                dao.inserir(m);
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao salvar: " + e.getMessage());
        }
    }

    public void atualizar(int id, String nome, String cpf, String telefone, String tipo, String detalhe) throws Exception {
        if (id == 0) {
            throw new Exception("Clique em alguém na tabela antes de editar!");
        }
        if (nome.trim().isEmpty() || cpf.trim().isEmpty() || telefone.trim().isEmpty() || detalhe.trim().isEmpty()) {
            throw new Exception("Preencha todos os campos!");
        }

        try {
            if (tipo.equals("CLIENTE")) {
                Cliente c = new Cliente();
                c.setId(id);
                c.setNome(nome.trim());
                c.setCpf(cpf.trim());
                c.setTelefone(telefone.trim());
                c.setEndereco(detalhe.trim());
                dao.atualizar(c);
            } else {
                Mecanico m = new Mecanico();
                m.setId(id);
                m.setNome(nome.trim());
                m.setCpf(cpf.trim());
                m.setTelefone(telefone.trim());
                m.setEspecialidade(detalhe.trim());
                dao.atualizar(m);
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar: " + e.getMessage());
        }
    }

    public List<Pessoa> listar(String busca) throws Exception {
        try {
            return dao.listar(busca.trim());
        } catch (SQLException e) {
            throw new Exception("Erro ao listar: " + e.getMessage());
        }
    }

    public void excluir(int id) throws Exception {
        if (id == 0) {
            throw new Exception("Clique em alguém na tabela antes de excluir!");
        }
        try {
            dao.excluir(id);
        } catch (SQLException e) {
            throw new Exception("Erro ao excluir: " + e.getMessage());
        }
    }
}
