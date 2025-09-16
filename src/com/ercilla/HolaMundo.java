package com.ercilla;


public class HolaMundo {
        public static void main(String[] args){
           mensaje msg = new mensaje();
           String nombre = msg.SolicitarDatos("hola");
           msg.saludar(nombre);

        }

}
