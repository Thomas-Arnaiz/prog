/*5. Escribir un programa que mientras el usuario ingrese un número
entero menor que 100 y mayor a 1, muestre por pantalla si el
número es múltiplo de 2 y múltiplo de 3 simultáneamente. (¿Los
valores mencionados en el enunciado deberían ser constantes?.
De a poco habría que definirlos como constantes).
 */

public class ej5 {
    public ej5() {
    }

    public static void main(String[] var0) {

        System.out.print("Ingrese un numero entero menor que 100 y mayor a 1 ");
        int num = Utils.leerInt();

        while (num < 100 && num > 1) {
            if (num % 2 == 0 && num % 3 == 0) {
                System.out.println(num + " Es multipli de 2 y de 3");
            } else {
                System.out.println(num + " no Es multipli de 2 y de 3");
            }
            System.out.print("Ingrese un numero entero menor que 100 y mayor a 1 ");
            num = Utils.leerInt();
        }

    }

}