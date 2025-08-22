package tp_01_introduccionjava;

import java.util.Scanner;
/**
 * Ramiro Hualpa
 */
public class Ejemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese un número: ");
        int num = Integer.parseInt(sc.nextLine());
        int maxInt = Integer.MAX_VALUE;
        System.out.print("Ingrese un texto: ");
        String texto = sc.nextLine();
        System.out.println("\nNum: "+num+"\nTexto: "+texto);
        System.out.println("MAX Entero: "+maxInt);
        
        System.out.println("Numero entero: " + UtilRama.entradaEntero());
    }
}
