// Clase de prueba
public class TestCuenta {
    public static void main(String[] args) {

        // Cuenta de ahorros: saldo esperado 1030.0
        CuentaAhorros ahorros = new CuentaAhorros("001", 1000, "Ana", 3);
        ahorros.aplicarInteres();
        ahorros.mostrarInformacion();

        // Cuenta corriente: saldo esperado -200.0
        CuentaCorriente corriente = new CuentaCorriente("002", 1000, "Luis", 500);
        corriente.retirar(1200);
        corriente.mostrarInformacion();

        // Retirar 400 más se rechaza (llegaría a -600)
        try {
            corriente.retirar(400);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Cuenta normal: retirar más que el saldo lanza excepción
        Cuenta cuenta = new Cuenta("003", 100, "Marta");
        try {
            cuenta.retirar(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
