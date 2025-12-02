/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_7_parametros;

/**
 *
 * @author invitado
 */
public class Eva3_7_parametros {

    public static void main(String[] args) {
        int num = 5;
        System.out.println("Original = " + num);
        incrementar(num);// se manda una copia del valor almacenado
        System.out.println("Despues de incrementar = " + num);
        
    }
    public static void incrementar(int valor){
        valor = valor +1;
    }
}
