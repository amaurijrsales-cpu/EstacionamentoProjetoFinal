package org.example;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {


        Tarifario tarifario = new Tarifario(
                5.00,
                40.00,
                200.00,
                600.00
        );


        Estacionamento estacionamento = new Estacionamento(10, tarifario);




        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu(tarifario);
            System.out.print("Escolha uma opção: ");


            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            System.out.println();

            switch (opcao) {

                case 1:
                    System.out.print("Placa do veículo  : ");
                    String placa = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Modelo do veículo : ");
                    String modelo = scanner.nextLine().trim();
                    estacionamento.registrarEntrada(new Veiculo(placa, modelo));
                    break;


                case 2:
                    System.out.print("Placa do veículo  : ");
                    String placaSaida = scanner.nextLine().trim().toUpperCase();
                    estacionamento.registrarSaida(placaSaida);
                    break;


                case 3:
                    estacionamento.exibirVagasLivres();
                    break;


                case 4:
                    estacionamento.exibirTodasVagas();
                    break;


                case 5:
                    System.out.println(tarifario);
                    break;


                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

            System.out.println();
        }

        scanner.close();
    }


    private static void exibirMenu(Tarifario t) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      SISTEMA DE ESTACIONAMENTO           ║");
        System.out.printf( "║  Hora: R$%.2f | Diária: R$%.2f         ║%n",
                t.getValorHora(), t.getValorDiaria());
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1 - Registrar Entrada                   ║");
        System.out.println("║  2 - Registrar Saída / Calcular Valor    ║");
        System.out.println("║  3 - Exibir Vagas Livres                 ║");
        System.out.println("║  4 - Exibir Todas as Vagas               ║");
        System.out.println("║  5 - Tabela de Preços                    ║");
        System.out.println("║  0 - Sair                                ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}