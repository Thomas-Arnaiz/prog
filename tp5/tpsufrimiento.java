package tp5;



public class tpsufrimiento {
        final static int MAX = 5; 
         final static int MIN = 0;
         
    public static void main(String[] args) {

        

        
            char [] arreglo = {'B','C','D','E','A'};

            corrimintoD(arreglo);

            System.out.println("arreglo");
            imprimir(arreglo);
        
          


    }

        public static void corrimintoD(char [] arreglo) {

            char aux= arreglo[MAX-1];
             for (int pos=(MAX-1);pos > MIN; pos-- ){

                //en donde estoy parado se vuelve el anterior 
                
                arreglo[pos] = arreglo[pos-1];
                




             }

                arreglo[MIN]=aux;

        
    }


    public static void imprimir(char [] arreglo){

        for(int pos = 0 ; pos < MAX; pos++ ){

        System.out.print( arreglo[pos] );
        
        }
        System.out.println();



    }

}
