/*1. Escribir un diseño de programa que mientras que el usuario
ingrese un número distinto de 0, pida ingresar otro número y lo
imprima.

import java.util.*;

public class ej1 {

  public static void main(String[] args) {

    int numero = 1;
    System.out.println("ingresar un numero distinto de 0");
    numero = Utils.leerInt();

    while (numero != 0)

    {

      System.out.println("ingresar un numero ");
      int numero2 = Utils.leerInt();

      System.out.println("el numero que ingreso es " + numero2);

      System.out.println("ingresar otro numero distinto de 0");
      numero = Utils.leerInt();

    }

  }
}
*/




/*4. Hacer un método que dado un número entero con valor inicial 1,
haga una iteración incrementando el número de a uno hasta un
valor MAX = 4 (constante). Mientras itera deberá imprimir el
número. Luego invocarlo desde el programa principal y cuando
termina, imprimir por pantalla “terminó”.*/

public class ej1 {
static final int MAX = 4;

  public static void main(String[] args) {

        itera();

        System.out.println("termino");

  }

  public static void itera  (){

    for(int i=1; i<=MAX ; i++){

        System.out.println("numero " + i);
    }


  }

} 