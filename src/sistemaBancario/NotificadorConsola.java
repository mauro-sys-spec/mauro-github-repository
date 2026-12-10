package sistemaBancario;

public class NotificadorConsola implements Observador {

    @Override
    public void actualizar(String mensaje) {

        System.out.println("\n[NOTIFICACION BANCARIA]");
        System.out.println(mensaje);
    }
}