/*10. Escribir un programa que simule 1000 lanzamientos de un dado
y muestre por pantalla cuántas veces salió el valor del dado
correspondiente al número entero N ingresado por el usuario.
Considerar que el valor N ingresado se corresponda a un valor
posible para un dado. Usar la sentencia Math.random() que
devuelve un valor aleatorio real entre 0 y 1.
Para asignar un posible valor a la variable dado entero: dado = (int) (6 * Math.random() + 1)
 */

import tp5.Utils;

public class Ej10 {

    public static void main(String[] args) {


        
         System.out.println("ingrese numero entero entre 1 y 6 =");

            int valorN = Utils.leerInt();
            
         while (valorN <1 || valorN>6) {

 
         System.out.println("ingrese numero entero entre 1 y 6 =");


                valorN = Utils.leerInt();
            
         }


          int exito= exito(valorN);
          System.out.println("correspondiente al número entero N ingresado" + exito );

    }

    public static  int tirardado(){


         int dado = (int) (6 * Math.random() + 1);

         return dado;


    }


 public static int exito( int valorN){

    int count=0;
    int igual=0;
    
        //tirar 1000

        while ( count<1000) {

            
            
            int dado=tirardado();

            count++ ;

            if(valorN==dado){

                igual++;

            }
           
            
        }


        return igual;
        


    }

}








