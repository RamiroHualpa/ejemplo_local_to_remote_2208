package tp_01_introduccionjava;

import java.util.Scanner;

/**
 * Ramiro Hualpa
 */
public class EjercicioDeMuestra {
    public static void main(String[] args) {
        //Declaración de variables
        Scanner sc = new Scanner(System.in);
        int num;
        double numDouble;
        String textoUno, textoDos;
        final String TEXTO_CONSTANTE = "Texto constante";
        
        //Ingreso de datos
        
        //num = UtilRama.entradaEntero();
        System.out.println("Ingrese un numero: ");
        num = sc.nextInt();
        System.out.println("Ingrese un numero: ");
        numDouble = sc.nextDouble();
        System.out.println("Ingrese un texto: ");
        textoUno = sc.nextLine();
        
        System.out.println("Numero: " + num);
        System.out.println("Numero decimal: " + numDouble);
        System.out.println("Texto: " + textoUno);
        
        System.out.println("Final de ingreso de datos");
    }
}
