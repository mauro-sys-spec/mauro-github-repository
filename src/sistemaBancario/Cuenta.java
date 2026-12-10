package sistemaBancario;

public abstract class Cuenta {
	 protected int numeroCuenta;
	    protected double saldo;
	    protected Cliente cliente;

	    public Cuenta(int numeroCuenta, double saldo, Cliente cliente) {
	        this.numeroCuenta = numeroCuenta;
	        this.saldo = saldo;
	        this.cliente = cliente;
	    }

	    public int getNumeroCuenta() {
	        return numeroCuenta;
	    }

	    public double getSaldo() {
	        return saldo;
	    }

	    public Cliente getCliente() {
	        return cliente;
	    }

	    public void depositar(double cantidad) {
	        if (cantidad > 0) {
	            saldo += cantidad;
	            System.out.println("Deposito realizado correctamente.");
	        } else {
	            System.out.println("Cantidad no valida.");
	        }
	    }

	    public abstract void retirar(double cantidad);

	    public void mostrarCuenta() {
	        System.out.println("Numero de cuenta: " + numeroCuenta);
	        System.out.println("Titular: " + cliente.getNombre());
	        System.out.println("Saldo: $" + saldo);
	    }
	}

	
