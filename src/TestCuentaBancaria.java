public class TestCuentaBancaria {
    public static void main(String[] args) {
        CuentaAhorros cuentaAhorros = new CuentaAhorros("123456789", (double)1500.0F, "Juan Pérez", 0.05);
        CuentaCorriente cuentaCorriente = new CuentaCorriente("987654321", (double)-200.0F, "María López", (double)500.0F);
        System.out.println("Información de la Cuenta de Ahorros:");
        cuentaAhorros.mostrarInfo();
        System.out.println("\nInformación de la Cuenta Corriente:");
        cuentaCorriente.mostrarInfo();
    }
}
