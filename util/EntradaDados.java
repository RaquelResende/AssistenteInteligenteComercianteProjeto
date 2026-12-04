
package util;

import java.util.Scanner;

public class EntradaDados {

    public static Scanner sc = new Scanner(System.in);

    public static String lerTexto(String mensagem) {

        while (true) {

            System.out.println(mensagem);

            String texto = sc.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("O campo não pode ficar vazio!");
        }
    }

    public static int lerInteiro(String mensagem) {

        while (true) {

            try {

                System.out.println(mensagem);

                int valor = Integer.parseInt(sc.nextLine());

                if (valor >= 0) {
                    return valor;
                }

                System.out.println("Digite um número não negativo!");

            } catch (NumberFormatException e) {

                System.out.println("Digite um número inteiro válido!");
            }
        }
    }
}
