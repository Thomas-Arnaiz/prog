
/*9. Escribir un método que retorne el mayor de dos números. Usar
ese método para calcular el máximo de una serie de números
ingresados por el usuario (20 números en total). */

import tp5.Utils;

public class Ej9 {
    
    public static void main(String[] args) {

        

         System.out.println("ingrese numero 1 =");

        int numero1 = Utils.leerInt();

         System.out.println("ingrese numero 2 =");

        int numero2 = Utils.leerInt();

         System.out.println("ingrese numero 3 =");

        int numero3 = Utils.leerInt();

         System.out.println("ingrese numero 4 =");

        int numero4 = Utils.leerInt();

         System.out.println("ingrese numero 5 =");

        int numero5 = Utils.leerInt();
         System.out.println("ingrese numero 6 =");

        int numero6 = Utils.leerInt();
         System.out.println("ingrese numero 7 =");

        int numero7 = Utils.leerInt();
         System.out.println("ingrese numero 8 =");

        int numero8 = Utils.leerInt();
         System.out.println("ingrese numero 9 =");

        int numero9 = Utils.leerInt();

           System.out.println("ingrese numero 10 =");
              
        int numero10 = Utils.leerInt();

        int max;
     
        max=mayor(numero1, numero2);
        max=mayor(numero3,max);
        max=mayor(numero4,max);
        max=mayor(numero5,max);
        max=mayor(numero6,max);
        max=mayor(numero7,max);
        max=mayor(numero8,max);
        max=mayor(numero9,max);
        max=mayor(numero10,max);
        
        System.out.println("el maximo de los ingresados es "+ max);
    }

    public static int mayor (int numero1, int numero10  ) {


        if(numero1>numero10){

            return numero1;

        }else{


            return numero10;
        }



    }
}
