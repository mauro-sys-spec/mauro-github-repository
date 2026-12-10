package sistemaBancario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        SistemaBancario sistema = SistemaBancario.getInstancia();

        Banco banco = sistema.getBanco();

        NotificadorConsola notificador = new NotificadorConsola();

        banco.agregarObservador(notificador);

        int opcion;

        do {

            System.out.println("\n================================");
            System.out.println("       SISTEMA BANCARIO");
            System.out.println("================================");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("3. Crear cuenta bancaria");
            System.out.println("4. Consultar cuentas");
            System.out.println("5. Realizar deposito");
            System.out.println("6. Realizar retiro");
            System.out.println("7. Realizar transferencia");
            System.out.println("8. Consultar transacciones");
            System.out.println("9. Salir");
            System.out.println("================================");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese ID: ");
                    int id = entrada.nextInt();

                    entrada.nextLine();

                    System.out.print("Ingrese nombre: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese documento: ");
                    String documento = entrada.nextLine();

                    System.out.print("Ingrese telefono: ");
                    String telefono = entrada.nextLine();

                    Cliente cliente = new Cliente(
                        id, nombre, documento, telefono
                    );

                    banco.registrarCliente(cliente);

                    break;

                case 2:

                    banco.mostrarClientes();

                    break;

                case 3:

                    System.out.print("Ingrese ID del cliente: ");
                    int idCliente = entrada.nextInt();

                    Cliente titular = banco.buscarCliente(idCliente);

                    if (titular != null) {

                        System.out.print("Numero de cuenta: ");
                        int numero = entrada.nextInt();

                        System.out.print("Saldo inicial: ");
                        double saldo = entrada.nextDouble();

                        System.out.println("1. Cuenta de ahorros");
                        System.out.println("2. Cuenta corriente");
                        System.out.print("Seleccione tipo: ");

                        int tipo = entrada.nextInt();

                        if (saldo < 0) {
                            System.out.println("El saldo no puede ser negativo.");
                        } else if (tipo == 1) {

                            CuentaAhorros ahorro = new CuentaAhorros(
                                numero, saldo, titular
                            );

                            banco.crearCuenta(ahorro);

                        } else if (tipo == 2) {

                            System.out.print("Ingrese sobregiro: ");
                            double sobregiro = entrada.nextDouble();

                            if (sobregiro >= 0) {

                                CuentaCorriente corriente = new CuentaCorriente(
                                    numero, saldo, titular, sobregiro
                                );

                                banco.crearCuenta(corriente);

                            } else {
                                System.out.println("Sobregiro no valido.");
                            }

                        } else {
                            System.out.println("Tipo de cuenta no valido.");
                        }

                    } else {
                        System.out.println("Cliente no encontrado.");
                    }

                    break;

                case 4:

                    banco.mostrarCuentas();

                    break;

                case 5:

                    System.out.print("Numero de cuenta: ");
                    int cuentaDeposito = entrada.nextInt();

                    System.out.print("Cantidad a depositar: ");
                    double deposito = entrada.nextDouble();

                    banco.depositar(cuentaDeposito, deposito);

                    break;

                case 6:

                    System.out.print("Numero de cuenta: ");
                    int cuentaRetiro = entrada.nextInt();

                    System.out.print("Cantidad a retirar: ");
                    double retiro = entrada.nextDouble();

                    banco.retirar(cuentaRetiro, retiro);

                    break;

                case 7:

                    System.out.print("Cuenta de origen: ");
                    int origen = entrada.nextInt();

                    System.out.print("Cuenta de destino: ");
                    int destino = entrada.nextInt();

                    System.out.print("Cantidad a transferir: ");
                    double cantidad = entrada.nextDouble();

                    banco.transferir(origen, destino, cantidad);

                    break;

                case 8:

                    banco.mostrarTransacciones();

                    break;

                case 9:

                    System.out.println("Gracias por utilizar el sistema bancario.");

                    break;

                default:

                    System.out.println("Opcion no valida.");

                    break;
            }

        } while (opcion != 9);

        entrada.close();
    }
}