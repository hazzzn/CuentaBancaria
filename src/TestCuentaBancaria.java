public class TestCuentaBancaria {
    public static void main(String[] args) {
        // 1. Crear cuenta válida
        CuentaBancaria cuenta = new CuentaBancaria("Laura Gómez", 500.0);
        System.out.println("Estado inicial: " + cuenta);

        // 2. Operación válida
        cuenta.ingresar(200.0);
        System.out.println("Tras ingresar 200 €: " + cuenta);

        // 3. Intentar un retiro mayor que el saldo
        try {
            cuenta.retirar(1000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error en retiro: " + e.getMessage());
        }

        // 4. Intentar un ingreso negativo
        try {
            cuenta.ingresar(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error en ingreso: " + e.getMessage());
        }

        // 5. Mostrar saldo final
        System.out.println("Saldo final: " + cuenta.getSaldo() + " €");
    }
}
