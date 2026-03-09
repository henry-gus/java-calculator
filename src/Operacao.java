public enum Operacao {

    SOMA("+"),
    SUBTRACAO("-"),
    MULTIPLICACAO("*"),
    DIVISAO("/"),
    POTENCIA("**"),
    RAIZ("//");

    private String simbolo;

    Operacao(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public static Operacao fromString(String op) {

        for (Operacao operacao : Operacao.values()) {
            if (operacao.simbolo.equals(op)) {
                return operacao;
            }
        }

        throw new IllegalArgumentException("Operação inválida");
    }
}