package exercicios;

import java.util.Scanner;

public class Ex03ComparacaoCondicional {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int A = input.nextInt();
        System.out.print("Digite outro numero: ");
        int B = input.nextInt();

        int C;
        if (A == B) {
            C = A + B;
        }else {
            C = A * B;
        }
        System.out.println(C);

    }
}
