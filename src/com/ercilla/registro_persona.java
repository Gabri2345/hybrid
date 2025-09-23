package com.ercilla;

public record registro_persona(String nombre, String apellido) {
    public String toString(){
        //gafsffxaffas
        System.out.println("");
        return "%s %s" .formatted(nombre,apellido)
    }
}

