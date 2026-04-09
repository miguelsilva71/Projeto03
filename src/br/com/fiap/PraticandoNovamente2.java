package br.com.fiap;

import javax.swing.*;
import java.util.Scanner;

public class PraticandoNovamente2 {
    public static void main(String[] args) {
        int ano_hj, anoori, idade;
        String sixseven;
        try {
            sixseven = JOptionPane.showInputDialog("Digite a data do ano atual");
            ano_hj = Integer.parseInt(sixseven);
            sixseven = JOptionPane.showInputDialog("Digite sua data de nascimeto");
            anoori = Integer.parseInt(sixseven);
            idade = ano_hj - anoori;
            JOptionPane.showMessageDialog(null, "Ano atual" + ano_hj + "Ano do seu nascimento:" + anoori + "Sua idade é: " + idade);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Krl meu nobre você n sabe sua idade e o ano atual, ta perdido hein");
        }
    }
}