package com.cuento.controller;

import com.cuento.model.LectorLexico;

public class Controlador {
    private LectorLexico lector;

    public Controlador(){
        lector = new LectorLexico();
    }

    public String leer(String texto){
        return lector.analizar(texto);
    }
}
