
/*7. Escribir un programa que mientras que el usuario ingrese un
caracter dígito o caracter letra minúscula, imprima si es dígito o
letra minúscula, y si es letra minúscula imprimir si es vocal o
consonante.
 */

import tp5.Utils;

public class Ej7b {

    public static void main(String[] args) {
        boolean minuscula = false;
        boolean digito = false;

        System.out.println("Ingrese un caracter: ");
     

        char caracter = Utils.leerChar();
        

        while () {

            if (caracter >= '0' && caracter <= '9') {
                digito = true;

            } else {

                minuscula = true;

            }
        }
        if (caracter >= '0' && caracter <= '9') {
            digito = true;

        } else {

            minuscula = true;

        }

        while (minuscula == true || digito == true) {

            if (digito == true) {
                System.out.println("Es un digito");
            } else {
                if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u') {

                    System.out.println("es una vocal");

                } else {
                    System.out.println("es una consonante");

                }
                caracter = Utils.leerChar();

            }

        }

    }
}
