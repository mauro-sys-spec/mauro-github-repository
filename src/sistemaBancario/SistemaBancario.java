package sistemaBancario;

public class SistemaBancario {

    private static SistemaBancario instancia;

    private Banco banco;

    private SistemaBancario() {
        banco = new Banco("Banco Central");
    }

    public static SistemaBancario getInstancia() {

        if (instancia == null) {
            instancia = new SistemaBancario();
        }

        return instancia;
    }

    public Banco getBanco() {
        return banco;
    }
}
