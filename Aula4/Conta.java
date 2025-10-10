abstract class ContaBancaria {
    protected double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public abstract boolean sacar(double valor);
    public abstract void depositar(double valor);

    public double getSaldo() {
        return saldo;
    }
}

class ContaCorrente extends ContaBancaria {
    private static final double TAXA_SAQUE = 1.00;

    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor + TAXA_SAQUE <= saldo) {
            saldo -= (valor + TAXA_SAQUE);
            return true;
        }
        return false;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }
}

class ContaPoupanca extends ContaBancaria {
    public ContaPoupanca(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }
}

public class Conta {
    public static void main(String[] args) {
        ContaBancaria cc = new ContaCorrente(100);
        ContaBancaria cp = new ContaPoupanca(200);

        cc.depositar(50);
        System.out.println("Saldo CC após depósito: " + cc.getSaldo());
        cc.sacar(30);
        System.out.println("Saldo CC após saque: " + cc.getSaldo());

        cp.sacar(50);
        System.out.println("Saldo CP após saque: " + cp.getSaldo());
    }
}

