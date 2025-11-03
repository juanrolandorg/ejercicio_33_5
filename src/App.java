public class App {
    public static void main(String[] args) throws Exception {
        // programa en el que meto un numero y tengo q ver en que posicion esta un
        // digito
        System.out.print("Por favor introduzca un numero entero ");
        long numero_introducido = Integer.parseInt(System.console().readLine());

        System.out.print("Por favor introduzca el numero del que desea saber la posición");
        int digito = Integer.parseInt(System.console().readLine());

        System.out.print("Contando de izquierda a derecha, el "+ digito);
        System.out.print("aparece dentro de  " +numero_introducido);
        System.out.print("en las siguientes posiciones: ");
    //copiamos el numero
    long numero = numero_introducido;
    //añadimos un 1 por si acabara en 0
    numero= numero *10 +1;  
    long volteado = 0;
    int longitud = 0;
    int posicion = 1;
    if (numero ==0){
        longitud =1;
    }
    while (numero >0) {
    volteado = (volteado *10) + (numero % 10);
    numero /=10;
    longitud ++;
    }
    //comprobamos la posicion
    while (volteado!=1){
        if((volteado % 10)== digito){
            System.out.print(posicion +" ");
        }
        volteado /= 10;
        posicion ++;
    }
    System.out.println("");
        
    }
}
