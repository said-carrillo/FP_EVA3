/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_12_sobrecarga_2;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Eva3_12_sobrecarga_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String resu;
        double valor;
        resu = capturar("introduce el nombre del cliente");
        System.out.println(resu);
        valor = capturar("salario del cliente", 0.0);
        System.out.println(valor);
        int edad;
        edad = capturar("edad del cliente", 1);
        System.out.println(edad);
    }
    public static String capturar(String mensaje){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        return captu.nextLine();
    }
     public static double capturar(String mensaje, double dummy){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        return captu.nextDouble();
    }
      public static int capturar(String mensaje, int dummy){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        return captu.nextInt();
}
}
