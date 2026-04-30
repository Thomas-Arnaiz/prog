
/*7. Realizar un programa que dado dos números enteros y un
carácter (todos ingresados por el usuario) muestre por pantalla el
resultado de una operación matemática básica según el valor del
carácter ingresado. Si se ingresó el carácter ‘a’ debe realizar la
suma, para ‘b’ la resta, para ‘c’ la multiplicación y para ‘d’ la
división entre ambos números ‘*/

import tp5.Utils;

public class Ej7 {

    public static void main(String[] args) {

        System.out.println("ingrese numero 1 =");

        int numero1 = Utils.leerInt();

        System.out.println("ingrese numero 2 =");

        int numero2 = Utils.leerInt();

        System.out.println("ingrese una letra minuscula=");

        char letra = Utils.leerChar();

        System.out.println(letra);

        switch (letra) {

            case 'a':
                // Si se ingresó el carácter ‘a’ debe realizar la suma

                int suma = numero1 + numero2;

                System.out.println("la suma de los numeros ingresados es " + suma);

                break;

            case 'b':

                int resta = numero1 - numero2;

                System.out.println("la resta de los numeros ingresados es " + resta);

                break;

            case 'c':

                int multiplicacion = numero1 * numero2;

                System.out.println("la multiplicacion de los numeros ingresados es " + multiplicacion);

                break;

            case 'd':

                if (numero2 == 0) {

                    System.out.println("flaquito estas dividiendo por 0 ");

                    int divide = numero1 / numero2;

                    System.out.println("la multiplicacion de los numeros ingresados es " + divide);

                }
                break;

            default:

                System.out.println("no ingresaste ningun caso valido flaco ");

        }

    }

}
