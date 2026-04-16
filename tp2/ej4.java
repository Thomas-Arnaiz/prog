

/*Escribir un programa donde el usuario ingrese un número entre 0
y 999, y muestre un mensaje de cuántos dígitos tiene. Además, si
tiene 3 dígitos debe informar qué número es.*/





public class ej4 {
    public ej4() {
    }

    public static void main(String[] var0) {
        System.out.print("Ingrese un numero entre 0 y 999: ");
        String num = Utils.leerString();
        int valor = Integer.parseInt(num); // para validar rango

        if (valor >= 0 && valor <= 999) {
            
            System.out.println("El numero tiene " + num.length() + " digitos");
            if (num.length() == 3) {
                System.out.println("El numero es " + num);
            }
            
            
        } else {
            System.out.println("El numero no esta entre 0 y 999");
        }   
    }
}
