package cuentas;

public class Main {

    public static void main(String[] args) {
        CCuenta cuenta1;

        // Crear el objeto cuenta
        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);

        // Llamada al método operativa_cuenta con la cantidad que queremos ingresar
        operativa_cuenta(cuenta1, 695); // 695 es un ejemplo de cantidad
    }

    /**
     * Método que engloba las operaciones de la cuenta.
     * @param cuenta1 Objeto de tipo CCuenta
     * @param cantidad Cantidad a ingresar
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        double saldoActual;

        // Mostrar saldo inicial
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        // Retirar una cantidad fija (igual que tu código original)
        try {
            cuenta1.retirar(2300);
        } catch (Exception e) {
            System.out.println("Fallo al retirar");
        }

        // Ingresar la cantidad pasada como parámetro
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.println("Fallo al ingresar");
        }
    }
}
