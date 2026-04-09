import java.util.Scanner;

public class EntradaDeDado {
    public static void main(String[] args) {
        int num1, num2, resultado;
        //declaração de um objeto da classe
        Scanner scan;

        //tratamento de erros
        try {
            //instanciação de um objeto
            scan = new Scanner(System.in);
            System.out.println("Digite dois números inteiros");
            num1 = scan.nextInt();
            num2 = scan.nextInt();
            resultado = num1+num2;
            System.out.println("Valor 1: " + num1 + "Valor 2: " + num2 + "Soma de valores: " + resultado);

        } catch (Exception e) {
            System.out.println("Tá dando erro ai no número chefe");
        }


    }
}
