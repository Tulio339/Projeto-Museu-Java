/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author rafaelmelom
 */
public class Funcionario {
    // Atributos
    private int id;
    private String nome;
    private String cpf;
    private String cargo;
    private double salario;
    private int tempo_carreira;
    
    // Construtor
    public Funcionario () {
        id = -1;
        nome = "";
        cpf = "";
        cargo = "";
        salario = 0.;
        tempo_carreira = -1;
    }
    
    public Funcionario (int id, String nome, String cpf, String cargo, double salario, 
            int tempo_carreira) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.salario = salario;
        this.tempo_carreira = tempo_carreira;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getTempo_carreira() {
        return tempo_carreira;
    }

    public void setTempo_carreira(int tempo_carreira) {
        this.tempo_carreira = tempo_carreira;
    }
    
    @Override
    public String toString () {
        return nome + " - " + cpf;
    }
}
