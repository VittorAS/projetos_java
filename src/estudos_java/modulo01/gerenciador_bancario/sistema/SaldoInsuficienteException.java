package estudos_java.modulo01.gerenciador_bancario.sistema;

public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String message) {
        super(message);
    }
}
