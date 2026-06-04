O operador ternário é uma forma compacta de escrever um bloco if/else em uma única linha. Ele avalia uma condição e retorna um valor se for verdadeira, ou outro valor se for falsa.

Sintaze Básica (javascript):
condicao ? valorSeVerdadeiro : valorSeFalso;

-> Condicao: Expressão avaliada como verdadeira ou falsa.
? -> Representa o "então"( ou início do bloco if).
: -> Representa o "senão"(ou o início do bloco else).

Ternário::
String parOuImpar = numero % 2 == 0 ? "Par" : "Ímpar";

If/Else::
String parOuImpar;

if (numero % 2 == 0) {
    parOuImpar = "Par";
} else {
    parOuImpar = "Ímpar";
}

If/Else em codigo completo:::

import java.util.Scanner;

public class OperadorTernario {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        String parOuImpar;

        if (numero % 2 == 0) {
            parOuImpar = "Par";
        } else {
            parOuImpar = "Ímpar";
        }

        System.out.println(parOuImpar);

        scanner.close();
    }
}
