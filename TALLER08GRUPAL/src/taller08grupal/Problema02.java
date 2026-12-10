/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller08grupal;

/**
 *
 * @author LEGION
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double tempefaren = 16;
        double tempcelcius = 0;
        String reporte = "";
        for (int i = 0; i <= 20; i++) {
            tempefaren = tempefaren + 4;
            tempcelcius = (5.0 / 9.0) * (tempefaren - 32);
            reporte = String.format("%sOperacion(%d) Fahrenheit: %.2f ===> "
                    + "Celcius: %.2f\n", reporte, i, tempefaren, tempcelcius);

        }
        System.out.printf(reporte);
    }

}
