
/*  Escribir un programa que solicite el ingreso de un número mayor a
50, y lo muestre por pantalla en caso de ser múltiplo de 2 o 3, sino
muestre un mensaje que informe dicha situación.*/

/*public class ej3 {
    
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
*/
public class ej3 {

    
  

    static final int MAX = 15;

    public static void main(String[] args) {

        int[] arreglo = new int[MAX];

        agregar(arreglo);

        mostrar(arreglo);

    }

    public static int valida() {

        System.out.println(" ingresa un valor pibe ");
        int valor = Utils.leerInt();
        while (valor < 1 || valor > 12) {

            valor = Utils.leerInt();

        }

        return valor;

    }

    public static void agregar(int[] arreglo) {

        for (int i = 0; i < MAX; i++) {

            int valido = valida();

            arreglo[i] = valido;

        }

    }

    public static void mostrar(int[] arreglo) {

        for (int i = 0; i < MAX; i++) {

            System.out.println("tu arreglo te quedo asi papa " + arreglo[i]);

        }

    }
}