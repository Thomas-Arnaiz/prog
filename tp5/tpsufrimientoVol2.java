package tp5;

public class tpsufrimientoVol2 {

    final static int MAX = 5;
    final static int MIN = 0;

    public static void main(String[] args) {

       
        char [] arreglo = {'E','A','B','C','D'};

        System.out.println("arreglo =");
        corrimintoI(arreglo);
        imprimir(arreglo);
        
    }

    public static void corrimintoI(char[] arreglo) {


        char aux= arreglo[MIN];

        for(int pos = MIN; pos<MAX-1; pos++ ){

          

            arreglo[pos] = arreglo[pos+1];


        }

        arreglo[MAX-1] = aux;
    }


    public static void imprimir(char [] arreglo){

        for(int pos = 0 ; pos < MAX; pos++ ){

         System.out.print( arreglo[pos] );
        
        }
            System.out.println();



    }


    

}
