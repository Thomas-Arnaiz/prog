package tp5;

import java.util.Scanner;

/*1. Cargar un arreglo de tamaño 15, pidiendo el ingreso por teclado
de valores entre 1 y 12. Luego mostrar cómo quedó cargado*/

public class ej1 {

    static final int MAX = 15;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int[] arreglo = new int[MAX];

        agregar(arreglo);
        
        mostrar(arreglo);

        

    }

    public static int valida() {

        System.out.println(" ingresa un valor pibe ");
        int valor = scanner.nextInt();
        while (valor < 1 || valor > 12) {
            System.out.println("Valor invalido. Ingrese un numero entre 1 y 12:");
            valor = scanner.nextInt();
        }

        return valor;

    }





    public static void agregar(int[]arreglo) {

       

        for(int i=0;i<MAX; i++){

            int valido= valida();

            arreglo[i]= valido;




        }
    
    }


public static void mostrar(int[]arreglo) {

    for(int i=0;i<MAX; i++){

            
    System.out.println("tu arreglo te quedo asi papa " + arreglo[i]);



        }

    
}
}





