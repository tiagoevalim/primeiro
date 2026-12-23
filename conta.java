
public class conta {

    private int numeroConta;
    private String proprietario;
    private double saldo;

    public conta(int numeroConta, String proprietario, double depositoInicial) {
        this.numeroConta = numeroConta;
        this.proprietario = proprietario;
        deposito(depositoInicial);
    }

    public conta(int numeroConta, String proprietario) {
        this.numeroConta = numeroConta;
        this.proprietario = proprietario;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposito(double valor) {
        saldo += valor;
    }

    public void saque(double valor) {
        saldo -= valor + 5.00;
    }

    public String toString() {
        return "conta  " + numeroConta + "proprietario  " + proprietario + "saldo  " + String.format("%.2f", saldo);
    }
}
