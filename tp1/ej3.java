

 /*  Escribir un programa que solicite el ingreso de un número mayor a
50, y lo muestre por pantalla en caso de ser múltiplo de 2 o 3, sino
muestre un mensaje que informe dicha situación.*/



public class ej3 {
    
    public ej3() {
    }

    public static void main(String[] var0) {
        System.out.print("Ingrese un numero MAYOR A 50: ");
        int num = Utils.leerInt();

        if (num % 2 == 0 || num % 3 == 0) {
            System.out.println("Es multiplo de 2 o 3");
        } else {
            System.out.println("No es multiplo de 2 o 3");
        }
    }
}
