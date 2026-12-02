/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import java.sql.SQLException;
import java.util.List;
import model.Veiculo;
import persistence.FipeService;
import persistence.VeiculoDAO;

public class VeiculoController {

    private VeiculoDAO dao = new VeiculoDAO();
    private FipeService fipeService = new FipeService();

    public void salvar(String placa, String modelo, String marca, String anoTexto) throws Exception {
        if (placa.trim().isEmpty() || modelo.trim().isEmpty() || marca.trim().isEmpty()) {
            throw new Exception("Preencha todos os campos!");
        }

        int ano;
        try {
            ano = Integer.parseInt(anoTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("O ano precisa ser um número!");
        }

        Veiculo v = new Veiculo();
        v.setPlaca(placa.trim().toUpperCase());
        v.setModelo(modelo.trim());
        v.setMarca(marca.trim());
        v.setAno(ano);
        v.setStatus("DISPONIVEL");

        try {
            dao.salvar(v);
        } catch (SQLException e) {
            throw new Exception("Erro ao salvar veículo no banco: " + e.getMessage());
        }
    }

    public List<Veiculo> listar() throws Exception {
        try {
            return dao.listar();
        } catch (SQLException e) {
            throw new Exception("Erro ao buscar veículos: " + e.getMessage());
        }
    }
    public List<String> listarMarcasFipe() throws Exception {
        return fipeService.buscarMarcas();
    }

    public List<String> listarModelosFipe(String codigoMarca) throws Exception {
        return fipeService.buscarModelos(codigoMarca);
    }
    public List<Veiculo> buscar(String texto) throws Exception {
        try {
            if (texto.trim().isEmpty()) {
                return dao.listar();
            }
            return dao.buscar(texto.trim());
        } catch (SQLException e) {
            throw new Exception("Erro ao buscar veículo: " + e.getMessage());
        }
    }

    public void atualizar(int id, String placa, String modelo, String marca, String anoTexto) throws Exception {
        if (id == 0) {
            throw new Exception("Clique em um veículo na tabela antes de editar!");
        }
        if (placa.trim().isEmpty() || modelo.trim().isEmpty() || marca.trim().isEmpty() || anoTexto.trim().isEmpty()) {
            throw new Exception("Preencha todos os campos!");
        }

        int ano;
        try {
            ano = Integer.parseInt(anoTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("O ano precisa ser um número!");
        }

        Veiculo v = new Veiculo();
        v.setId(id);
        v.setPlaca(placa.trim().toUpperCase());
        v.setModelo(modelo.trim());
        v.setMarca(marca.trim());
        v.setAno(ano);

        try {
            dao.atualizar(v);
        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar veículo: " + e.getMessage());
        }
    }

    public void excluir(int id) throws Exception {
        if (id == 0) {
            throw new Exception("Clique em um veículo na tabela antes de excluir!");
        }
        try {
            dao.excluir(id);
        } catch (SQLException e) {
            throw new Exception("Erro ao excluir veículo: " + e.getMessage());
        }
    }
}