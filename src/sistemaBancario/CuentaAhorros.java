package sistemaBancario;

public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(int numeroCuenta, double saldo, Cliente cliente) {
        super(numeroCuenta, saldo, cliente);
    }

    @Override
    public void retirar(double cantidad) {

        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("Saldo insuficiente o cantidad no valida.");
        }
    }
}