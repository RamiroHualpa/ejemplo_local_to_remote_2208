package tp_01_introduccionjava;

import java.util.Scanner;

/**
 * Ramiro Hualpa
 */
public class UtilRama {
    static Scanner sc = new Scanner(System.in);
    public static int entradaEntero(){
        System.out.print("Ingrese un num entero: ");
        int num = Integer.parseInt(sc.nextLine());
        if(num > 0){
            System.out.println("Es positivo");
        }else {
            System.out.println("Es negativo");
        }
        return num;
    }
}
