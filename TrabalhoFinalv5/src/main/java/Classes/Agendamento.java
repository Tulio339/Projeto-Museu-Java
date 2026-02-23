/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;
import java.sql.Date;
/**
 *
 * @author rafaelmelom
 */
public class Agendamento {
    // Atributos
    private int id;
    private String instituicao;
    private Date data_visita;
    private int quantidade_pessoas;
    private double preco_pessoa;
    private String nome_responsavel;
    private String telefone_responsavel;
    private int funcionario_res_id;
    
    // Construtores
    public Agendamento(int id, String instituicao, Date data_visita, int quantidade_pessoas, 
            double preco_pessoa, String nome_responsavel, int funcionario_res_id) {
        this.id = id;
        this.instituicao = instituicao;
        this.data_visita = data_visita;
        this.quantidade_pessoas = quantidade_pessoas;
        this.preco_pessoa = preco_pessoa;
        this.nome_responsavel = nome_responsavel;
        this.funcionario_res_id = funcionario_res_id;
    }

    public Agendamento() {
        id = -1;
        instituicao = "";
        data_visita = new Date(System.currentTimeMillis());
        quantidade_pessoas = 0;
        preco_pessoa = 0;
        nome_responsavel = "";
        funcionario_res_id = -1;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public Date getData_visita() {
        return data_visita;
    }

    public void setData_visita(Date data_visita) {
        this.data_visita = data_visita;
    }

    public int getQuantidade_pessoas() {
        return quantidade_pessoas;
    }

    public void setQuantidade_pessoas(int quantidade_pessoas) {
        this.quantidade_pessoas = quantidade_pessoas;
    }

    public double getPreco_pessoa() {
        return preco_pessoa;
    }

    public void setPreco_pessoa(double preco_pessoa) {
        this.preco_pessoa = preco_pessoa;
    }

    public String getNome_responsavel() {
        return nome_responsavel;
    }

    public void setNome_responsavel(String nome_responsavel) {
        this.nome_responsavel = nome_responsavel;
    }

    public String getTelefone_responsavel() {
        return telefone_responsavel;
    }

    public void setTelefone_responsavel(String telefone_responsavel) {
        this.telefone_responsavel = telefone_responsavel;
    }
    
    public int getFuncionario_res_id() {
        return funcionario_res_id;
    }

    public void setFuncionario_res_id(int funcionario_res_id) {
        this.funcionario_res_id = funcionario_res_id;
    }  
}