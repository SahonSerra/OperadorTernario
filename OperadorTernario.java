// exemplo do uso de Operador Ternário em java;
// Numero é impar ou par;

import java.util.Scanner;

public class OperadorTernario {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        String parOuImpar = numero % 2 == 0 ? "Par" : "Ímpar";
        System.out.println(parOuImpar);

        scanner.close();
    }
}
