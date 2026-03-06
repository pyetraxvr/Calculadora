package geometria;

import java.util.Scanner;

public class Calculadora {

    private double lado;
    private double base;
    private double altura;
    private double raio;
    private int opcao;

    Scanner sc = new Scanner(System.in);

    public void menu() {
        System.out.println("1 - Calcular Área do Quadrado");
        System.out.println("2 - Calcular Área do Retângulo");
        System.out.println("3 - Calcular Área do Círculo");
        System.out.println("4 - Sair");
    }

    public void executar() {

        System.out.print("Escolha uma opção: ");
        opcao = sc.nextInt();

        switch (opcao) {

            case 1:
                System.out.print("Digite o lado: ");
                lado = sc.nextDouble();
                double areaQuadrado = lado * lado;
                System.out.printf("Área do quadrado: %.2f\n", areaQuadrado);
                break;

            case 2:
                System.out.print("Digite a base: ");
                base = sc.nextDouble();
                System.out.print("Digite a altura: ");
                altura = sc.nextDouble();
                double areaRetangulo = base * altura;
                System.out.printf("Área do retângulo: %.2f\n", areaRetangulo);
                break;

            case 3:
                System.out.print("Digite o raio: ");
                raio = sc.nextDouble();
                double areaCirculo = 3.14 * (raio * raio);
                System.out.printf("Área do círculo: %.2f\n", areaCirculo);
                break;

            case 4:
                System.out.println("Programa encerrado");
                break;

            default:
                System.out.println("Opção inválida");
        }
    }
}
