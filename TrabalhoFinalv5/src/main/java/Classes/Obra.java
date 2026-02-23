/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;
import java.sql.Date;
import java.time.OffsetDateTime;

/**
 *
 * @author rafaelmelom
 */
public class Obra {
    // Atributos
    private int id;
    private String nome_obra;
    private int tipo_id;
    private String artista;
    private double valor_estimado;
    private Date ano_criacao;
    private Date data_cadastro;
    
    // Construtor
    public Obra () {
        id = -1;
        nome_obra = "";
        tipo_id = -1;
        artista = "";
        valor_estimado = 0.;
        ano_criacao = new Date(System.currentTimeMillis());
        data_cadastro = new Date(System.currentTimeMillis());
    }
    
    public Obra (int id, String nome_obra, int tipo_id, String artista, int valor_estimado, 
            Date ano_criacao, Date data_cadastro) {
        this.id = id;
        this.nome_obra = nome_obra;
        this.tipo_id = tipo_id;
        this.artista = artista;
        this.valor_estimado = valor_estimado;
        this.ano_criacao = ano_criacao;
        this.data_cadastro = data_cadastro;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_obra() {
        return nome_obra;
    }

    public void setNome_obra(String nome_obra) {
        this.nome_obra = nome_obra;
    }

    public int getTipo_id() {
        return tipo_id;
    }

    public void setTipo_id(int tipo_id) {
        this.tipo_id = tipo_id;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public double getValor_estimado() {
        return valor_estimado;
    }

    public void setValor_estimado(double valor_estimado) {
        this.valor_estimado = valor_estimado;
    }

    public Date getAno_criacao() {
        return ano_criacao;
    }

    public void setAno_criacao(Date ano_criacao) {
        this.ano_criacao = ano_criacao;
    }

    public Date getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(Date data_cadastro) {
        this.data_cadastro = data_cadastro;
    }
}
