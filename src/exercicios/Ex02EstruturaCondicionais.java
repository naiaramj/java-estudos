package exercicios;

import java.util.Scanner;

public class Ex02EstruturaCondicionais {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        double numero = input.nextDouble();

        if (numero % 2 == 0){
            System.out.println("Seu número é Par ");
        } else {
            System.out.println("Seu número é Ímpar ");
        }

        if (numero == 0) {
            System.out.println("Zero");
        }else if(numero < 0){
            System.out.println("Negativo");
        } else {
            System.out.println("Positivo");
        }
    }
}
