package com.ercilla;

public record registro_persona(String nombre, String apellido) {
    public String toString(){
        System.out.println("");
        return "%s %s" .formatted(nombre,apellido)
    }
}
WQDSWQ
