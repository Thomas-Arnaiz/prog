
/*6. Escribir un programa que mientras el usuario ingrese un caracter
distinto del caracter ‘’, muestre por pantalla si es carácter dígito, o
si es carácter vocal minúscula. Cuando ingrese ‘*’ debe terminar.¨a */

import tp5.Utils;

public class ej6 {

    public static void main(String[] args) {
        System.out.println("Ingrese un caracter: ");
        char caracter = Utils.leerChar();
        while (caracter != '*') {
            if (caracter >= '0' && caracter <= '9') {
                System.out.println("Es un número");
            } else if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o'
                    || caracter == 'u') {
                System.out.println("Es una vocal minuscula");
            } else {
                System.out.println("Es una consonante o no es minuscula");
            }
            caracter = Utils.leerChar();

        }

    }
}


