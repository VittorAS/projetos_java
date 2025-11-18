package estudos_java.modulo01.gerenciador_bancario.sistema;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }
    public double getSaldo(){
        return this.saldo;
    }

    public void sacar(double valor) throws SaldoInsuficienteException{
       if (valor <= 0){
           throw new SaldoInsuficienteException("O valor do saque deve ser positivo.");
       } if (valor > this.saldo){
           throw new SaldoInsuficienteException("Saldo Insuficiente. Saldo:" + getSaldo() + ". Tentativa de Saque: " + valor);
        } else {
           this.saldo -= valor;
           System.out.println("Saldo atual: " + this.saldo);
        }
    }
}
