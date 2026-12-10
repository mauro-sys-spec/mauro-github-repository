package sistemaBancario;

public class GestorSistema {

    private Observador[] observadores = new Observador[10];

    private int totalObservadores = 0;

    public void agregarObservador(Observador observador) {

        if (totalObservadores < observadores.length) {
            observadores[totalObservadores] = observador;
            totalObservadores++;
        }
    }

    public void notificar(String mensaje) {

        for (int i = 0; i < totalObservadores; i++) {
            observadores[i].actualizar(mensaje);
        }
    }
}