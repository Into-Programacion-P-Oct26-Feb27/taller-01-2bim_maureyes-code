/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller08grupal;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author LEGION
 */
public class Problema04 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String nombre;
        double saldo;
        String reporte="REPORTE OPERACIONES BANCARIAS\n\n";
        System.out.println("Ingrese el nombre del cliente: ");
        nombre = entrada.nextLine();
        System.out.println("Ingrese saldo del cliente: ");
        saldo = entrada.nextDouble();
        reporte = String.format("%sCliente: %s\n");

    }
}
