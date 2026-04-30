
/* 1. Escribir un programa completo (declaración de constantes y
    variables, carga de datos, procesamiento e impresión de
    resultados) para cada caso o ítem que:
    a. solicite un número e indique si es positivo o negativo.
    b. solicite un número e imprima “grande” si es mayor a 100 y
    “chico “ si es menor.
    c. solicite un número del 1 al 7 e imprima el día de la semana.
    d. solicite una letra e imprima si es vocal o consonante.
    e. solicite 3 números e imprima “creciente” si los tres números
    están en orden creciente, “decreciente” si están*/

public class ej1 {

    public ej1() {
    }

    public static void main(String[] var0) {
        System.out.print("Ingrese un numero: ");
        int num = Utils.leerInt();
        if (num <= 0) {
            System.out.println("Es negativo");
        } else {
            System.out.println("Es positivo");
        }

        System.out.print("Ingrese otro numero: ");
        int num2 = Utils.leerInt();

        if (num2 > 100) {
            System.out.println("Es grande");
        } else {
            System.out.println("Es chico");
        }

        System.out.print("Ingrese numero de la semana: ");
        int num3 = Utils.leerInt();

        if (num3 == 1) {
            System.out.println("Lunes");
        } else if (num3 == 2) {
            System.out.println("Martes");
        } else if (num3 == 3) {
            System.out.println("Miercoles");
        } else if (num3 == 4) {
            System.out.println("Jueves");
        } else if (num3 == 5) {
            System.out.println("Viernes");
        } else if (num3 == 6) {
            System.out.println("Sabado");
        } else if (num3 == 7) {
            System.out.println("Domingo");
        } else {
            System.out.println("Numero invalido");
        }
        System.out.print("Ingrese letra: ");
        String letra = Utils.leerString();
        if (letra.equals("a") || letra.equals("e") || letra.equals("i") || letra.equals("o") || letra.equals("u")) {
            System.out.println("Es vocal");
        } else {
            System.out.println("Es consonante");
        }
        System.out.print("Ingrese 3 numeros: ");
        int num4 = Utils.leerInt();
        int num5 = Utils.leerInt();
        int num6 = Utils.leerInt();
        if (num4 < num5 && num5 < num6) {
            System.out.println("Es creciente");
        } else {
            System.out.println("Es decreciente");
        }       
        System.out.print("Ingrese letra: ");
        String letra2 = Utils.leerString();
        if (letra2.equals("a") || letra2.equals("e") || letra2.equals("i") || letra2.equals("o") || letra2.equals("u")) {
            System.out.println("Es vocal");
        } else {
            System.out.println("Es consonante");
        }
        System.out.print("Ingrese 3 numeros: ");
        int num7 = Utils.leerInt();
        int num8 = Utils.leerInt();
        int num9 = Utils.leerInt();
        if (num7 < num8 && num8 < num9) {
            System.out.println("Es creciente");
        } else {
            System.out.println("Es decreciente");
        }
        System.out.print("Ingrese 3 numeros: ");
        int num10 = Utils.leerInt();
        int num11 = Utils.leerInt();
        int num12 = Utils.leerInt();
        if (num10 < num11 && num11 < num12) {
            System.out.println("Es creciente");
        } else {
            System.out.println("Es decreciente");
        }
    }
}
