import java.util.Scanner;

public class App {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("====== CALCULADORA ======");
            System.out.println("Operações: Adição(+) | Subtração(-) | Multiplicação (*) | Divisão (/) | Exponenciação (**) | Raiz Quadrada (//)");
            System.out.print("Digite a operação (ou 'exit' para sair): ");

            String entrada = scanner.next();

            if (entrada.equals("exit")) {
                break;
            }

            try {

                Operacao op = Operacao.fromString(entrada);

                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();

                if (op == Operacao.RAIZ) {

                    double resultado = Calculadora.calcular(num1, num1, op);
                    System.out.println("Resultado: " + resultado);

                    continue;
                }

                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();

                double resultado = Calculadora.calcular(num1, num2, op);

                System.out.println("Resultado: " + resultado);

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        }

        scanner.close();
    }
}