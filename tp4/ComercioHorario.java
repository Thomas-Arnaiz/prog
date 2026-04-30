/*1. Un comercio de la ciudad, que realiza horario de corrido de 8:30hs a
19hs, necesita un programa que responda si está abierto o cerrado
cuando un usuario/cliente ingresa una hora determinada (hora y
minutos).*/

import tp5.Utils;

public class ComercioHorario {


    
    public static int obtenerEntero(int inf, int sup) {

        System.out.println("ingrese un entero");

        int hora= Utils.leerInt();
        while (hora < inf || hora > sup) {

            System.out.println("ingrese un valor entero valido");
            hora= Utils.leerInt();
            
        }

        return hora;
    }

    public static void main(String[] args) {


        int horaApertura = 8; // hora de apertura
        int minutoApertura = 30; // minuto de apertura
        int horaCierre = 19; // hora de cierre
        int minutoCierre = 30; // minuto de cierre
        int hora = obtenerEntero(0, 23);
        System.out.println("ingrese minutos");
        int minuto = obtenerEntero(0, 59);

        // Comprobamos si la hora ingresada está dentro del horario
        // de apertura y cierre
        if( (hora > horaApertura  || hora == horaApertura  && minuto >= minutoApertura) && (hora < horaCierre || hora == horaCierre  && minuto >= minutoCierre)) {
            System.out.println("El comercio está abierto.");
        } else {
            System.out.println("El comercio está cerrado.");
        }
    }

}