package com.example.Aplicacion1;

import java.io.Serializable;


public class Encapsulador implements Serializable {

    private int imagen;
    private String titulo;
    private String texto;
    private boolean datol;


    public Encapsulador(int idimagen, String textoTitulo, String textoContenido, boolean favorito) {
        this.imagen = idimagen;
        this.titulo = textoTitulo;
        this.texto = textoContenido;
        this.datol = favorito;
    }


    public String get_textoTitulo() {
        return titulo;
    }

    public String get_textoContenido() {
        return texto;
    }

    public int get_idimagen() {
        return imagen;
    }

    public boolean get_checkBooleano() {
        return datol;
    }
}