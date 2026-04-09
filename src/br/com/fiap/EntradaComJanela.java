package br.com.fiap;

import javax.swing.*;

public class EntradaComJanela {
    public static void main(String[] args) {
        int num1, num2, resultado;
        String auxiliar;
        try {
            auxiliar = JOptionPane.showInputDialog("Digite um número inteiro");
            num1 = Integer.parseInt(auxiliar);
            auxiliar = JOptionPane.showInputDialog("Digite um outro número inteiro");
            num2 = Integer.parseInt(auxiliar);
            resultado = num1 + num2;
            JOptionPane.showMessageDialog(null,"Valor 1: " + num1 + "Valor 2: " + num2 + "Soma de valores: " + resultado );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Krl vc errou chefe");

        }
    }
}
