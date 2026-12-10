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
        double saldoactual;
        int op;
        int contA = 0;
        int contB = 0;
        int contC = 0;
        double deposito = 0;
        double retiro = 0;
        double totaldeposito = 0;
        double totalretiro = 0;
        String reporteresumen = "\nResumen de operaciones:\n\n";
        String reportenombre = "\nREPORTE DE OPERACIONES BANCARIAS\n\n";
        String reportefinal = "";

        System.out.println("Ingrese el nombre del cliente: ");
        nombre = entrada.nextLine();
        System.out.println("Ingrese saldo del cliente: ");
        saldo = entrada.nextDouble();
        saldoactual = saldo;

        reportenombre = String.format("%sCliente: %s\nSaldo inicial: $%.2f\n",
                reportenombre, nombre, saldo);

        do {
            System.out.printf("OPERACIONES BANCARIAS\n\n1. Consultar saldo"
                    + "\n2. Depositar dinero\n3. Retirar dinero\n4. Finalizar"
                    + " operaciones\n\nSeleccione una opcion: ");
            op = entrada.nextInt();

            if (op == 1) {
                contA = contA + 1;
                System.out.printf("Saldo actual: $%.2f%n", saldoactual);
            } else {
                if (op == 2) {
                    System.out.printf("Monto que desea depositar: ");
                    deposito = entrada.nextDouble();
                    if (deposito <= 0) {
                        System.out.println("No se permite depositos con valores de 0 o menos");
                    } else {
                        saldoactual = saldoactual + deposito;
                        totaldeposito = totaldeposito + deposito;
                        contB = contB + 1;
                    }
                } else {
                    if (op == 3) {
                        System.out.println("Ingrese el valor que desea retirar: ");
                        retiro = entrada.nextDouble();
                        if (retiro <= 0 || retiro > saldoactual) {
                            System.out.println("No se puede realizar el retiro");
                        } else {
                            saldoactual = saldoactual - retiro;
                            totalretiro = totalretiro + retiro;
                            contC = contC + 1;
                        }
                    }
                }
            }

        } while (op != 4);

        reporteresumen = String.format("%sNúmero de consultas de saldo: %d\n"
                + "Número de depósitos: %d\n"
                + "Número de retiros: %d\n"
                + "Total depositado: $%.2f\n"
                + "Total retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                reporteresumen, contA, contB, contC,
                totaldeposito, totalretiro, saldoactual);

        reportefinal = String.format("%s%s", reportenombre, reporteresumen);
        System.out.println(reportefinal);
    }
}
