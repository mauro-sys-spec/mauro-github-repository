package sistemaBancario;

public class Transaccion {

    private String tipo;
    private double cantidad;
    private int numeroCuenta;
    private String descripcion;

    public Transaccion(String tipo, double cantidad, int numeroCuenta, String descripcion) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.numeroCuenta = numeroCuenta;
        this.descripcion = descripcion;
    }

    public void mostrarTransaccion() {
        System.out.println("Tipo: " + tipo);
        System.out.println("Cantidad: $" + cantidad);
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("--------------------------");
    }
}
