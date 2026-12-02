/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Cliente extends Pessoa {
    private String endereco;

    public Cliente() {
        super();
    }

    public Cliente(int id, String nome, String cpf, String telefone, String endereco) {
        super(id, nome, cpf, telefone);
        this.endereco = endereco;
    }

    @Override
    public String getResumo() {
        return "Cliente: " + getNome() + " | Endereço: " + endereco;
    }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}