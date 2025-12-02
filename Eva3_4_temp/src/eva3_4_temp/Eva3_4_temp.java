/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package eva3_4_temp;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Eva3_4_temp {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        double fahr, resu;
        System.out.println("grados fahrenheit");
        fahr = captu.nextDouble();
        resu = convertirFarCelcius(fahr);
        System.out.println(fahr + "fahrenheit = " + resu + "°C");     
    }
     public static double convertirFarCelcius(double fahr){
        double resu = (fahr - 32) / 1.8;
        return resu;
     }
    public static double convertirKelvFahr(){
        Scanner captu = new Scanner(System.in);
        double kelv, res;
        System.out.println("grados kelvin");
        kelv = captu.nextDouble();
        res = convertirKelvFahr(kelv);
        System.out.println(kelv + "kervin = " + res + "°K");
     }
    public static double convertirKelvFahr(double kelv){
        double res =(kelv - 273.15) * 9 / 5 + 32;
        return res;
}
}

     
    


