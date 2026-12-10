package sistemaBancario;

public class CuentaCorriente extends Cuenta {

    private double sobregiro;

    public CuentaCorriente(int numeroCuenta, double saldo, Cliente cliente, double sobregiro) {
        super(numeroCuenta, saldo, cliente);
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double cantidad) {

        if (cantidad > 0 && cantidad <= saldo + sobregiro) {
            saldo -= cantidad;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("No hay saldo ni sobregiro suficiente.");
        }
    }
}
