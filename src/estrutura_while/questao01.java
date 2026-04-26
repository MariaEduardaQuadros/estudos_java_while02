/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que permita ao usuário converter números inteiros positivos
 * para binário.
 * 
 * O programa deve funcionar em modo repetitivo, perguntando se o usuário deseja converter
 * um novo número.
 * 
 * Enquanto o usuário responder "S":
 * - Ler um número inteiro positivo
 * - Converter o número para binário
 * - Exibir o resultado da conversão
 * 
 * Além disso, o programa deve:
 * - Contar quantos números primos foram informados
 * - Identificar o maior número primo digitado
 * - Verificar se em algum momento houve uma sequência de 3 números primos consecutivos
 *   e armazenar essa sequência
 * 
 * Ao final, exibir:
 * - quantidade de números primos
 * - maior número primo
 * - se houve ou não sequência de 3 primos consecutivos
 * - a sequência encontrada (se existir)
 */

package estrutura_while;

import java.util.Scanner;

public class questao01 {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		String binario = "";

		int cont = 0;
		int maiorPrimo = 0;

		int contSeq = 0;
		boolean teve3 = false;

		String sequencia = "";

		System.out.println("Converter numero?");
		String opcao = s.next();

		while (opcao.equalsIgnoreCase("S")) {

			System.out.println("Informe um valor inteiro positivo");
			int num = s.nextInt();

			// verificação de primo
			boolean ehPrimo = num >= 2;

			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					ehPrimo = false;
					break;
				}
			}

			// lógica de primos
			if (ehPrimo) {

				cont++;

				if (num > maiorPrimo) {
					maiorPrimo = num;
				}

				contSeq++;
				sequencia = sequencia + " " + num;

				if (contSeq == 3) {
					teve3 = true;
				}

			} else {
				// quebra sequência se não for primo
				contSeq = 0;
				sequencia = "";
			}

			// conversão para binário
			int aux = num;
			binario = "";

			while (aux >= 2) {
				int resto = aux % 2;
				binario = resto + binario;
				aux = aux / 2;
			}

			binario = aux + binario;
			System.out.println("Binário: " + binario);

			System.out.println("Converter numero?");
			opcao = s.next();
		}

		System.out.println("\nQuantidade de números primos: " + cont);
		System.out.println("Maior número primo informado: " + maiorPrimo);

		if (teve3) {
			System.out.println("Houve sequência de 3 números primos consecutivos");
			System.out.println("Sequência: " + sequencia);
		} else {
			System.out.println("Não houve sequência de 3 números primos consecutivos");
		}

		System.out.println("FIM");

	}
}