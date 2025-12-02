/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_10_arreglo;

/**
 *
 * @author invitado
 */
public class Eva3_10_arreglo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] arreglo1, arreglo2;
        arreglo1= new int[10];
        arreglo2= new int[20];
        llenarArreglo(arreglo1);
        imprimirArreglo(arreglo1);
        llenarArreglo(arreglo2);
        imprimirArreglo(arreglo2);
    }
    public static void llenarArreglo(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++){
            arreglo[i] = (int)(Math.random() * 100);
        }
    }
    public static void imprimirArreglo(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++){
            System.out.println("[" + arreglo[i] + "]");
    }
    
    } 
}
