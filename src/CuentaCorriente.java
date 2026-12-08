// Cuenta corriente: permite quedarse en negativo hasta un límite
public class CuentaCorriente extends Cuenta {

    private double sobregiro;

    public CuentaCorriente(String numeroCuenta, double saldo, String titular, double sobregiro) {
        super(numeroCuenta, saldo, titular);
        this.sobregiro = sobregiro;
    }

    // Se sobrescribe para que el saldo pueda bajar hasta -sobregiro
    @Override
    public void retirar(double cantidad) {
        if (cantidad <= 0 || saldo - cantidad < -sobregiro) {
            throw new IllegalArgumentException("No se puede retirar " + cantidad);
        }
        saldo = saldo - cantidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Sobregiro: " + sobregiro);
    }
}
