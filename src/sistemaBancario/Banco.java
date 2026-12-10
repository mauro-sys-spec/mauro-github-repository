package sistemaBancario;

public class Banco {

    private String nombre;
    private GestorSistema gestor = new GestorSistema();

    private Cliente[] clientes = new Cliente[100];
    private Cuenta[] cuentas = new Cuenta[100];
    private Transaccion[] transacciones = new Transaccion[500];

    private int totalClientes = 0;
    private int totalCuentas = 0;
    private int totalTransacciones = 0;
    
    public void agregarObservador(Observador observador) {
        gestor.agregarObservador(observador);
    }

    public Banco(String nombre) {
        this.nombre = nombre;
    }

    public void registrarCliente(Cliente cliente) {

        if (totalClientes < clientes.length) {
            clientes[totalClientes] = cliente;
            totalClientes++;

            System.out.println("Cliente registrado correctamente.");
        } else {
            System.out.println("No hay espacio para mas clientes.");
        }
    }

    public void mostrarClientes() {

        if (totalClientes == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (int i = 0; i < totalClientes; i++) {
            System.out.println("--------------------------");
            clientes[i].mostrarInformacion();
        }
    }

    public Cliente buscarCliente(int id) {

        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getId() == id) {
                return clientes[i];
            }
        }

        return null;
    }

    public void crearCuenta(Cuenta cuenta) {

        if (totalCuentas < cuentas.length) {
            cuentas[totalCuentas] = cuenta;
            totalCuentas++;

            System.out.println("Cuenta creada correctamente.");
        } else {
            System.out.println("No hay espacio para mas cuentas.");
        }
    }

    public Cuenta buscarCuenta(int numeroCuenta) {

        for (int i = 0; i < totalCuentas; i++) {
            if (cuentas[i].getNumeroCuenta() == numeroCuenta) {
                return cuentas[i];
            }
        }

        return null;
    }

    public void mostrarCuentas() {

        if (totalCuentas == 0) {
            System.out.println("No hay cuentas registradas.");
            return;
        }

        for (int i = 0; i < totalCuentas; i++) {
            System.out.println("--------------------------");
            cuentas[i].mostrarCuenta();
        }
    }

    public void depositar(int numeroCuenta, double cantidad) {

        Cuenta cuenta = buscarCuenta(numeroCuenta);

        if (cuenta != null && cantidad > 0) {

            cuenta.depositar(cantidad);

            registrarTransaccion(
                "Deposito", cantidad, numeroCuenta, "Deposito bancario"
            );

            gestor.notificar("Se realizo un deposito de $"
                + cantidad + " en la cuenta " + numeroCuenta);

        } else {

            System.out.println("Cuenta no encontrada o cantidad no valida.");

        }
    }
    public void retirar(int numeroCuenta, double cantidad) {

        Cuenta cuenta = buscarCuenta(numeroCuenta);

        if (cuenta != null && cantidad > 0) {

            double saldoAnterior = cuenta.getSaldo();

            cuenta.retirar(cantidad);

            if (cuenta.getSaldo() < saldoAnterior) {

                registrarTransaccion(
                    "Retiro", cantidad, numeroCuenta, "Retiro bancario"
                );

                gestor.notificar("Se realizo un retiro de $"
                    + cantidad + " en la cuenta " + numeroCuenta);
            }

        } else {

            System.out.println("Cuenta no encontrada o cantidad no valida.");

        }
    }
    public void transferir(int cuentaOrigen, int cuentaDestino, double cantidad) {

        Cuenta origen = buscarCuenta(cuentaOrigen);
        Cuenta destino = buscarCuenta(cuentaDestino);

        if (origen == null || destino == null || origen == destino || cantidad <= 0) {

            System.out.println("Datos de transferencia no validos.");
            return;
        }

        double saldoAnterior = origen.getSaldo();

        origen.retirar(cantidad);

        if (origen.getSaldo() < saldoAnterior) {

            destino.depositar(cantidad);

            registrarTransaccion(
                "Transferencia enviada", cantidad, cuentaOrigen,
                "Transferencia a cuenta " + cuentaDestino
            );

            registrarTransaccion(
                "Transferencia recibida", cantidad, cuentaDestino,
                "Transferencia desde cuenta " + cuentaOrigen
            );

            gestor.notificar("Se realizo una transferencia de $"
                + cantidad + " desde la cuenta " + cuentaOrigen
                + " hacia la cuenta " + cuentaDestino);

            System.out.println("Transferencia realizada correctamente.");

        } else {

            System.out.println("No se pudo realizar la transferencia.");

        }
    }
    private void registrarTransaccion(String tipo, double cantidad,
            int numeroCuenta, String descripcion) {

        if (totalTransacciones < transacciones.length) {

            transacciones[totalTransacciones] = new Transaccion(
                tipo, cantidad, numeroCuenta, descripcion
            );

            totalTransacciones++;

        } else {
            System.out.println("No hay espacio para mas transacciones.");
        }
    }

    public void mostrarTransacciones() {

        if (totalTransacciones == 0) {
            System.out.println("No hay transacciones registradas.");
            return;
        }

        for (int i = 0; i < totalTransacciones; i++) {
            transacciones[i].mostrarTransaccion();
        }
    }

    public String getNombre() {
        return nombre;
    }
}
