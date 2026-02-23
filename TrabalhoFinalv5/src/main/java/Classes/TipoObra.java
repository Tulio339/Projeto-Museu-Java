/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author rafaelmelom
 */
public class TipoObra {
    // Atributos
    private int id;
    private String descricao;
    
    // Construtores
    public TipoObra () {
        id = -1;
        descricao = "";
    }
    
    public TipoObra (int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    @Override
    public String toString() {
        return descricao;
    }
}
