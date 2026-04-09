package br.com.fiap;

import java.util.Scanner;

public class Praticando {
    public static void main(String[] args) {
        float p1, p2, p3, p4, resultado;
        Scanner scan;
        try {
            scan = new Scanner(System.in);
            System.out.println("Digite a nota da prova 1");
            System.out.println("Digite a nota da prova 2");
            System.out.println("Digite a nota da prova 3");
            System.out.println("Digite a nota da prova 4");
            p1 = scan.nextFloat();
            p2 = scan.nextFloat();
            p3 = scan.nextFloat();
            p4 = scan.nextFloat();
            resultado = (p1 + p2 + p3 + p4) / 4;
            System.out.println("Valor 1:  " + p1 +  "Valor 2:  " + p2 +  "Valor 3:  " + p3 +  "Valor 4:  "  + p4 +  "Média das provas:  " + resultado);
        } catch (Exception e) {
            System.out.println("Tu é burro mn, tenta de novo ai vai so que escreve igual gente dessa vez");
        }
    }
}
