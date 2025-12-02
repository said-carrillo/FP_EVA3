/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_14_metodos;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Eva3_14_metodos {


    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valor;
        do{
            imprimirMenu();
            valor = captu.nextInt();
        
        switch(valor){
            case 1:
                System.out.println("area del circulo");
                
                break;
            case 2:
                System.out.println("area del rectangulo");
                
                break;
            case 3:
                break;
            case 4:
                break;
        }
    }while(valor != 4);
    
        
    }
    public static void imprimirMenu(){
        System.out.println("bienvenido al sistema");
        System.out.println("elige la opcion necesaria");
        System.out.println("1. area del circulo");
        System.out.println("2. area del rectangulo");
        System.out.println("3. area del trapecio");
        System.out.println("4. terminar");
        
    }
    public static double area(double radio, boolean esCirculo) {
            Scanner captu = new Scanner(System.in);
            System.out.println("radio del circulo");
            radio = captu.nextDouble();
            System.out.println("area del circulo = " + area);
            return captu.nextLine();
            
            
            
    }
}
