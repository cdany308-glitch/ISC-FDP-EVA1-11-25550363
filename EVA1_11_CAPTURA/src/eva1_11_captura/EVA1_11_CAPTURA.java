/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_11_captura;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_11_CAPTURA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //CALCULO DE VELOCIDAD
        //SOLICITAR DISTANCIA (M) Y TIEMPO (S)
        //CALCULAR LA VELOCIDA (M/S)
        //DECLARAR VARIABLES Y SCANNER
        Scanner input = new Scanner(System.in);
        double distancia, velocidad, tiempo, velocidadKmH;
        
      
        
        
        //SOLICITAR DATOS
        System.out.println("Captura la distancia en metros:");
        distancia = input.nextDouble();
        System.out.println("Captura el tiempo en segundos");
        tiempo = input.nextDouble();
        
        
        
        
        
        
       
        
        //SOLICITAR CALCULOS
        velocidad = distancia / tiempo;
        
        //MOSTRAR RESULTADOS
        System.out.println("La velocidad m/s es:");
        System.out.println(velocidad);
        velocidadKmH = velocidad * 3.6;
        System.out.println("La velocidad es km/hr es:");
        System.out.println(velocidadKmH);
        
    }
    
}
