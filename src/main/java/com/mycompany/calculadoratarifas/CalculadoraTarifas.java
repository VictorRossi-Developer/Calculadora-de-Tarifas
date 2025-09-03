/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoratarifas;

/**
 *
 * @author Victor 1DS/AMS
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraTarifas {
    public static void main(String[] args) {
        
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha o tipo de transporte:");
        System.out.println("1 - Onibus urbano");
        System.out.println("2 - Metro");
        System.out.println("3 - Trem intermunicipal");
        System.out.println("4 - Onibus rodoviario");
        
        int opcao = 0;
        int qtd = 0;
        double total = 0; 

        try {
            System.out.print("Digite a opcao: ");
            opcao = sc.nextInt();

            System.out.print("Digite a quantidade de bilhetes: ");
            qtd = sc.nextInt();

            if (qtd < 0) {
                System.out.println("Quantidade de bilhetes nao pode ser negativa.");
                sc.close();
                return;
            }

            switch (opcao) {
                case 1:
                    total = qtd * 4.40;
                    break;
                case 2:
                    total = qtd * 5.00;
                    break;
                case 3:
                    total = qtd * 8.50;
                    break;
                case 4:
                    total = qtd * 12.00;
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    sc.close();
                    return;
            }

            System.out.printf("Valor total da compra: R$ %.2f%n", total);

        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Por favor, digite um numero inteiro.");
        } finally {
            sc.close();
        }
    }
}