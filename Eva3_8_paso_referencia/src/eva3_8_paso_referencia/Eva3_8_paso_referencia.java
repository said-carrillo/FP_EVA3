/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_8_paso_referencia;

/**
 *
 * @author invitado
 */
public class Eva3_8_paso_referencia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] datos = new int[1];
        datos[0] = 5;
        System.out.println("Original = " + datos[0]);
        incrementar(datos);
        System.out.println("daspues de incrementar = " + datos[0]);
    }
     public static void incrementar(int [] arreglo){
        System.out.println(arreglo);
        for (int i = 0; i < arreglo.length; i++);
        arreglo[i] = arreglo[i] + 1;
    }
    
}
