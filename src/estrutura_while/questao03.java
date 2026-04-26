/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que receba dados de vários cursos até que
 * o usuário digite "X" para encerrar.
 * 
 * Para cada curso, o programa deve ler:
 * - código do curso
 * - número de vagas
 * - número de candidatos masculinos
 * - número de candidatos femininos
 * 
 * O programa deve calcular:
 * - candidatos por vaga
 * - percentual de candidatos femininos
 * 
 * Além disso, deve:
 * - identificar o curso com maior número de candidatos por vaga
 * - listar os cursos que possuem candidatos por vaga maior ou igual a 2.5
 * - calcular a participação feminina geral de todos os cursos informados
 * 
 * Ao final, exibir todos os resultados.
 */

package estrutura_while;

import java.util.Scanner;

public class questao03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String codigo;

        int vagas, masc, fem;

        double cpVaga, porcentFem;

        double maiorCpVaga = 0;
        String cursoMaior = "";

        // acumuladores
        String cursos2_5 = "";

        int totalFemGeral = 0;
        int totalCandidatosGeral = 0;

        System.out.print("Digite o código do curso (ou X para sair): ");
        codigo = sc.next();

        while (!codigo.equalsIgnoreCase("X")) {

            System.out.print("Número de vagas: ");
            vagas = sc.nextInt();

            System.out.print("Número de candidatos masculinos: ");
            masc = sc.nextInt();

            System.out.print("Número de candidatos femininos: ");
            fem = sc.nextInt();

            int total = masc + fem;

            if (vagas > 0 && total > 0) {

                cpVaga = (double) total / vagas;

                porcentFem = ((double) fem / total) * 100;

                System.out.println("\nCurso: " + codigo);
                System.out.println("Candidatos por vaga: " + cpVaga);
                System.out.println("Porcentagem feminina: " + porcentFem + "%");

                // maior índice
                if (cpVaga > maiorCpVaga) {
                    maiorCpVaga = cpVaga;
                    cursoMaior = codigo;
                }

                // cursos com cpVaga >= 2.5
                if (cpVaga >= 2.5) {
                    cursos2_5 += codigo + " ";
                }

                // acumuladores gerais
                totalFemGeral += fem;
                totalCandidatosGeral += total;
            }

            System.out.println("\n---------------------\n");

            System.out.print("Digite o código do curso (ou X para sair): ");
            codigo = sc.next();
        }

        System.out.println("Maior número de candidatos por vaga: " + maiorCpVaga);
        System.out.println("Curso correspondente: " + cursoMaior);

        System.out.println("Cursos com cpVaga >= 2,5: " + cursos2_5);

        if (totalCandidatosGeral > 0) {
            double participacaoFem =
                    ((double) totalFemGeral / totalCandidatosGeral) * 100;

            System.out.println("Participação feminina geral: " + participacaoFem + "%");
        }
    }
}