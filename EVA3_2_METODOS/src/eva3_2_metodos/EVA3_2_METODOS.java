/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_2_metodos;
public class EVA3_2_METODOS {
    public static void main(String[] args){
        repetirMensaje("hola", 5);
    }
    public static void repetirMensaje(String mensaje, int repeticion){
        for (int i = 1; i <= repeticion; i++){
            System.out.println(mensaje);
        }
    }
    
}
