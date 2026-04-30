
/*Buscar un elemento en un arreglo de caracteres ya cargado de
tamaño 10 y mostrar la/s posición/es del elemento, en caso de no
estar indicarlo también. */

package tp5;

import java.util.Scanner;

public class ej4 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int[] arreglo = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

       mostrar(arreglo);

        System.out.println("ingresa un valor entre 0 y 9");
        int busqueda = scanner.nextInt();

        while (busqueda < 0 || busqueda > 9) {

            System.out.println("No ingresaste un valor valido entre 0 y 9, volve a intentarlo = ");

            busqueda = scanner.nextInt();

        }

    }

    public static void mostrar(int[] arreglo) {

           System.out.println("arreglo = ");

        for (int i = 0; i < arreglo.length; i++) {

          
            System.out.println("[" + arreglo[i] + "]");

        }

    }

}
