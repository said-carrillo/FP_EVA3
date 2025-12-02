/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_11_captura.d;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Eva3_11_capturaD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] clientes = new String[5];
        double[] credito = new double[5];
        capturarClientes(credito);
        imprimirArreglo(clientes);
        imprimirArreglo(credito);
    }
    public static void capturarClientes(String[] clientes){
        Scanner captu = new Scanner(System.in);
        for (int i = 0; i < clientes.length; i ++);
        System.out.println("nombre del cliente");
        clientes[1] = captu.nextLine();
        System.out.println("credito: ");
        credito[i] = captu.nextDouble();
        captu.nextDouble();
        
        
        
    }
     public static void imprimirArreglo(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++){
            System.out.println("[" + arreglo[i] + "]");
}
     }
     
        public static void imprimirArreglo(double[] credito){
        for (int i = 0; i < credito.length; i++){
            System.out.println("[" + credito[i] + "]");
       // System.out.println("");
}
        }
}