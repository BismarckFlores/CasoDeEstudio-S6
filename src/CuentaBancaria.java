import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
    private final String numeroCuenta;
    private final String nombreCliente;
    private double saldo;

    private List<String> historial = new ArrayList<>();

    public CuentaBancaria(String numeroCuenta, String nombreCliente, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombreCliente = nombreCliente;
        this.saldo = saldo;
    }

    public void depositar(double saldo) {
        this.depositar(saldo, null);
    }

    public void depositar(double cantidad, CuentaBancaria cuentaTransferencia) {
        if (cantidad > 0) {
            saldo += cantidad;
            historial.add("Depositado - " + cantidad + (cuentaTransferencia != null ? " (Transferencia de " + cuentaTransferencia.getNumeroCuenta() + ", " + cuentaTransferencia.getNombreCliente() + ")"  : ""));
            System.out.println("Depósito exitoso. Saldo actual: " + saldo);
        } else {
            System.out.println("Cantidad de depósito no válida.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad de retiro no válida.");
        } else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo -= cantidad;
            historial.add("Retirado - " + cantidad);
            System.out.println("Retiro exitoso. Saldo actual: " + saldo);
        }
    }

    public void transferir(double cantidad, CuentaBancaria cuenta) {
        if (cantidad <= 0) {
            System.out.println("Cantidad de transferencia no válida.");
        } else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente para la transferencia.");
        } else {
            saldo -= cantidad;
            cuenta.depositar(cantidad, this);
            historial.add("Transferencia - " + cantidad + " - Cuenta: " + cuenta.getNumeroCuenta() + ", " + cuenta.getNombreCliente());
            System.out.println("Transferencia exitosa. Saldo actual: " + saldo);
        }
    }

    public double consultarSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getHistorial() {
        StringBuilder sb = new StringBuilder();
        for (String transaccion : historial) {
            sb.append(transaccion).append("\n");
        }
        return sb.toString();
    }
}
