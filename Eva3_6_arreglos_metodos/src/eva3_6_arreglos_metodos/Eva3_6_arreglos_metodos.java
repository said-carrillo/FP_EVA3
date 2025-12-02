/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_6_arreglos_metodos;

/**
 *
 * @author invitado
 */
public class Eva3_6_arreglos_metodos {
    static String[] menu = {" productos", "ventas", "clientes", "salir"};
    static String[] productos = {" tacos", "gringas", "sopes", "torta"};
    public static void main(String[] args) {
        imprimirArreglo(menu);
        imprimirArreglo(productos);
    }
    public static void imprimirArreglo(String[] arreglo){
        for (int i = 0; i < arreglo.length; i++)
            System.out.println((i + 1) + "." + arreglo);[i]];
    }
            System.out.println("");
    }
    

