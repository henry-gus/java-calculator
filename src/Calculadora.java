import java.util.Scanner;


public class Calculadora {
    private static Scanner scanner = new Scanner(System.in); 
    
    public static double calcular(double num1,double num2, String op){
        switch (op) {
            case "+":
                return num1 + num2;

            case "-":
                return num1 - num2;
                
            case "*":
                return num1 * num2;

            case "/":
                if (num2 == 0) {
                    System.out.println("Erro: divisão por zero");
                    return 0;
                }
                return num1 / num2;

            case "**":
                
                return Math.pow(num1, num2);

            case "//":
                return Math.sqrt(num1); 
        
            default:
                return 0.0;
        }
    }
    public static void main(String[] args) throws Exception {
        String op;
        do {
                System.out.println("======CALCULADORA======");

                System.out.println("Operações: Adição(+) | Subtração(-) | Multiplicação (*) | Divisão (/) | Exponenciação (**) | Raiz Quadrada (//)");
                System.out.print("Digite a operação (ou exit): ");
                op = scanner.next();

                if ("exit".equals(op)) {
                    break;
                }

                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();

                if ("//".equals(op)) {
                    System.out.println(calcular(num1, num1, op));
                    continue;
                }

                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();

                System.out.println(calcular(num1, num2, op));

        } while(true);
        
        scanner.close();
    }
}
