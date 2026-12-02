/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Mecanico extends Pessoa {
    private String especialidade;

    public Mecanico() {
        super();
    }

    public Mecanico(int id, String nome, String cpf, String telefone, String especialidade) {
        super(id, nome, cpf, telefone);
        this.especialidade = especialidade;
    }

    @Override
    public String getResumo() {
        return "Mecânico: " + getNome() + " | Especialidade: " + especialidade;
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
}