/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_3_metodos;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Eva3_3_metodos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valor;
        do{
            imprimirMenu();
            valor = captu.nextInt();
        
        switch(valor){
            case 1:
                System.out.println("sumar numeros");
                realizarSuma();
                break;
            case 2:
                System.out.println("calcular potencia");
                realizarPotencia();
                break;
            case 3:
                break;
            case 4:
                break;
        }
    }while(valor != 4);
    }
    //imprimir un menu
    public static void imprimirMenu(){
        System.out.println("bienvenido al sistema");
        System.out.println("elige la opcion necesaria");
        System.out.println("1. calcular una suma");
        System.out.println("2. calcular una potencia");
        System.out.println("3. imprimir un mensaje");
        System.out.println("4. terminar");
        
    }
    public static void realizarSuma(){
        
            Scanner captu = new Scanner(System.in);
            int val1, val2;
            
            System.out.println("valor 1:");
            val1 = captu.nextInt();
            
            System.out.println("valor 2:");
            val2 = captu.nextInt();
            
            int resu = sumar(val1, val2);
            System.out.println("la suma es" + resu);
        }
        public static void sumar(int num1, int num2){
            return num1 + num2;
        }

        //calcular una potencia
        public static void realizarPotencia(){
             Scanner captu = new Scanner(System.in);
            int val1, val2;
            System.out.println("base");
            val1 = captu.nextInt();
            System.out.println("exponente");
            val2 = captu.nextInt();
            int resu = calcularPotencia(val1, val2);
            
        }
        public static int calcularPotencia(int base, int expo){
            int potencia = 1;
            for (int i = 1; i <= expo; i ++){
                potencia = potencia + base;
            }
            
        
        }
}




