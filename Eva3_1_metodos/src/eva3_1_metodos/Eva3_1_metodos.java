/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_1_metodos;

/**
 *
 * @author invitado
 */
public class Eva3_1_metodos {
    
    public static void main(String[] args) {
        // invocar el metodo
        //llamada a procesimiento o funcion
        //1. se queremos recuperar el valor
        //1. guardar valor
        int resu = calcularCuadrado(4);
        System.out.println("el cuadrado de 4 es  " + resu);
        //2. usar el valor sin guardarlo
        System.out.println("el cuadrado de 4 es  " + calcularCuadrado(4));
        //3. no me interesa en resultado
        calcularCuadrado(4);
        
    }
    public static int calcularCuadrado(int num){
            //implementacion del metodo (cuerpo del metodo)
            int cuadrado = num * num;
            return cuadrado;//regresamos el resultado
            //ya no se puede poner codigo aqui
            //System.out.println()//error, no se puede poner codigo despues de return
    }
}
