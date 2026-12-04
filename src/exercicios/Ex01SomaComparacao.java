package exercicios;


import java.util.Scanner;

public class Ex01SomaComparacao {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor de A: ");
        double a = scanner.nextDouble();

        System.out.println("Digite o valor de B: ");
        double b = scanner.nextDouble();

        System.out.println("Digite o valor de C: ");
        double c = scanner.nextDouble();
        double soma = a + b;

        if ( soma < c) {
            System.out.println("Soma de A + B é menor que C");
        }else  if ( soma > c ) {
            System.out.println("C é menor que soma de A + B");
        }else
            System.out.println("C é igual à soma de A + B");
    }
}
