public class Calculadora {

    public static double calcular(double num1, double num2, Operacao op) {

        switch (op) {
            case SOMA:
                return num1 + num2;

            case SUBTRACAO:
                return num1 - num2;

            case MULTIPLICACAO:
                return num1 * num2;

            case DIVISAO:
                if (num2 == 0) {
                    throw new ArithmeticException("Divisão por zero");
                }
                return num1 / num2;

            case POTENCIA:
                return Math.pow(num1, num2);

            case RAIZ:
                return Math.sqrt(num1);

            default:
                throw new IllegalArgumentException("Operação inválida");
        }
    }
}