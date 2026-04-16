

/* Construir un programa que solicite desde teclado un número de
mes y posteriormente notifique por pantalla la cantidad de días de
ese mes. En el caso de que ingrese 2 como número de mes
(febrero) deberá además solicitar ingresar un número de año y,
dependiendo si es bisiesto o no con la siguiente sentencia:
((anio % 4 == 0) && ((anio % 100 != 0) || (anio % 400 == 0))) */



public class ej2 {
    
    public ej2() {
    }

    public static void main(String[] var0) {
        System.out.print("Ingrese un numero de mes: ");
        int num = Utils.leerInt();

        if (num == 2) {
            System.out.print("Ingrese un numero de año: ");
            int anio = Utils.leerInt();
            if ((anio % 4 == 0) && ((anio % 100 != 0) || (anio % 400 == 0))) {
                System.out.println("Es bisiesto");
            } else {
                System.out.println("No es bisiesto");
            }
        }

        else {
            System.out.println("El mes tiene 30 dias");
        }
    }
}



