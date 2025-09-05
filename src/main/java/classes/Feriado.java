/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.time.LocalDate;

public class Feriado {

    private int id;
    private LocalDate data;
    private String descricao;
    private String tipo;

    public Feriado(LocalDate data, String descricao, String tipo) {
        this.data = data;
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public Feriado(int id, LocalDate data, String descricao, String tipo) {
        this.id = id;
        this.data = data;
        this.descricao = descricao;
        this.tipo = tipo;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}