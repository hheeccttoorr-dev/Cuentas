// Clase padre Cuenta
public class Cuenta {

    protected String numeroCuenta;
    protected double saldo;     // protected para que las hijas puedan modificarlo
    protected String titular;

    public Cuenta(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    // Suma dinero al saldo
    public void ingresar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        saldo = saldo + cantidad;
    }

    // Resta dinero si hay saldo suficiente
    public void retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            throw new IllegalArgumentException("No se puede retirar " + cantidad);
        }
        saldo = saldo - cantidad;
    }

    public void mostrarInformacion() {
        System.out.println("Cuenta " + numeroCuenta + ", titular: " + titular + ", saldo: " + saldo);
    }
}
