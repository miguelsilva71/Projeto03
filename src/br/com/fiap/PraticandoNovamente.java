package br.com.fiap;

import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class PraticandoNovamente {
    public static void main(String[] args) {
        int p1, p2, p3, p4, resultado;
        String auxiliar;
        try {
            auxiliar = JOptionPane.showInputDialog("Digite a nota da prova 1");
            p1 = Integer.parseInt(auxiliar);
            auxiliar = JOptionPane.showInputDialog("Digite a nota da prova 2");
            p2 = Integer.parseInt(auxiliar);
            auxiliar = JOptionPane.showInputDialog("Digite a nota da prova 3");
            p3 = Integer.parseInt(auxiliar);
            auxiliar = JOptionPane.showInputDialog("Digite a nota da prova 4");
            p4 = Integer.parseInt(auxiliar);
            resultado = (p1 + p2 + p3 + p4) / 4;
            JOptionPane.showMessageDialog(null, "Valor 1:  " + p1 +  "Valor 2:  " + p2 +  "Valor 3:  " + p3 +  "Valor 4:  "  + p4 +  "Média das provas:  " + resultado);
        } catch (NumberFormatException e){
        JOptionPane.showMessageDialog(null, "Tu é burro mn, tenta de novo ai vai so que escreve igual gente dessa vez");
        {
        }

        }
        }
    }

