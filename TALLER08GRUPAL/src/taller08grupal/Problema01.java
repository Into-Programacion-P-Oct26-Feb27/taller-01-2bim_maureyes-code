/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller08grupal;

/**
 *
 * @author Carlos
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String cadenaFinal = "";

        int total1 = 0;
        int total2 = 0;
        int total3 = 0;
        int total4 = 0;

        for (int i = 30; i >= 10; i--) {

            int n1 = i;
            int n2 = i * 2;
            int n3 = i * 3;
            int n4 = i * 4;

            cadenaFinal += n1 + "-" + n2 + "-" + n3 + "-" + n4 + "\n";

            total1 += n1;
            total2 += n2;
            total3 += n3;
            total4 += n4;
        }

        cadenaFinal += "Totales = " + total1 + "-" + total2 + "-" + total3 + "-"
                + total4;

        System.out.println(cadenaFinal);
    }
}