/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que receba dados de várias mercadorias
 * até que o usuário digite "X" para encerrar.
 * 
 * Para cada mercadoria, o programa deve ler:
 * - nome
 * - preço de compra
 * - preço de venda
 * 
 * O programa deve calcular o percentual de lucro de cada item e classificá-lo em:
 * - lucro menor que 10%
 * - lucro entre 10% e 20%
 * - lucro maior que 20%
 * 
 * Além disso, o programa deve:
 * - Contar quantos produtos caíram em cada faixa de lucro
 * - Identificar a faixa de lucro que mais apareceu
 * - Identificar a faixa de lucro que menos apareceu
 * - Calcular a média do preço de compra e do percentual de lucro
 *   apenas da faixa menos frequente
 * 
 * Ao final, exibir todos os resultados.
 */

package estrutura_while;

import java.util.Scanner;

public class questao02 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int menor10 = 0;
        int entre10e20 = 0;
        int maior20 = 0;

        double somaCompraMenor10 = 0;
        double somaLucroMenor10 = 0;
        double somaCompra10a20 = 0;
        double somaLucro10a20 = 0;
        double somaCompraMaior20 = 0;
        double somaLucroMaior20 = 0;

        while (true) {

            System.out.print("Nome da mercadoria (ou X para sair): ");
            String nome = s.next();

            if (nome.equalsIgnoreCase("X")) {
                break;
            }

            System.out.print("Preço de compra: ");
            double compra = s.nextDouble();

            System.out.print("Preço de venda: ");
            double venda = s.nextDouble();

            double lucroPercentual = ((venda - compra) / compra) * 100;

            // classificação das faixas
            if (lucroPercentual < 10) {

                menor10++;
                somaCompraMenor10 += compra;
                somaLucroMenor10 += lucroPercentual;

            } else if (lucroPercentual <= 20) {

                entre10e20++;
                somaCompra10a20 += compra;
                somaLucro10a20 += lucroPercentual;

            } else {

                maior20++;
                somaCompraMaior20 += compra;
                somaLucroMaior20 += lucroPercentual;
            }
        }

        // identificar maior e menor ocorrência
        int maisApareceu = Math.max(menor10, Math.max(entre10e20, maior20));
        int menosApareceu = Math.min(menor10, Math.min(entre10e20, maior20));

        String faixaMais = "";
        String faixaMenos = "";

        if (maisApareceu == menor10) faixaMais = "Lucro < 10%";
        else if (maisApareceu == entre10e20) faixaMais = "Lucro 10% a 20%";
        else faixaMais = "Lucro > 20%";

        if (menosApareceu == menor10) faixaMenos = "Lucro < 10%";
        else if (menosApareceu == entre10e20) faixaMenos = "Lucro 10% a 20%";
        else faixaMenos = "Lucro > 20%";

        // médias da faixa menos frequente
        double mediaCompra = 0;
        double mediaLucro = 0;

        if (faixaMenos.equals("Lucro < 10%") && menor10 > 0) {

            mediaCompra = somaCompraMenor10 / menor10;
            mediaLucro = somaLucroMenor10 / menor10;

        } else if (faixaMenos.equals("Lucro 10% a 20%") && entre10e20 > 0) {

            mediaCompra = somaCompra10a20 / entre10e20;
            mediaLucro = somaLucro10a20 / entre10e20;

        } else if (faixaMenos.equals("Lucro > 20%") && maior20 > 0) {

            mediaCompra = somaCompraMaior20 / maior20;
            mediaLucro = somaLucroMaior20 / maior20;
        }

        // resultados finais
        System.out.println("\nRESULTADOS:");
        System.out.println("Faixa que mais apareceu: " + faixaMais);
        System.out.println("Faixa que menos apareceu: " + faixaMenos);

        System.out.println("Média valor de compra (faixa menos frequente): " + mediaCompra);
        System.out.println("Percentual médio de lucro (faixa menos frequente): " + mediaLucro);

    }
}