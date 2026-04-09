package br.com.fiap;

import java.util.Scanner;

public class Praticando2 {
    public static void main(String[] args) {
        int ano_hj, anoori, idade;
        Scanner data;
        try {
            data = new Scanner(System.in);
            System.out.println("Digite a data do ano atual");
            System.out.println("Digite sua data de nascimeto");
            ano_hj = data.nextInt();
            anoori = data.nextInt();
            idade = ano_hj - anoori;
            System.out.println("Ano atual: " + ano_hj + "Ano do seu nascimento: " + anoori + "Sua idade é: " + idade);
        } catch (Exception e) {
            System.out.println("Krl meu nobre você n sabe sua idade e o ano atual, ta perdido hein");
        }

    }
}
