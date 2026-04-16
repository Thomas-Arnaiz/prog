public class ej7 {

    public static void main(String[] args) {
            System.out.println("Ingrese un caracter: ");
            char caracter = Utils.leerChar();
              while ((caracter >= '0' && caracter <= '9') || (caracter >= 'a' && caracter <= 'z')) {
                if (caracter >= '0' && caracter <= '9' ) {
                    System.out.println("El caracter es un digito");
                    }
    
    
                else {
                    System.out.println("Es una letra minuscula");
                    if (caracter == 'a'||  caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u' )
                        System.out.println("Es una vocal");
                    else {
                        System.out.println("Es una consonante");
    
    
    
                }
    
    
              }
              caracter = Utils.leerChar(); 
    
        }
    
    }
    }