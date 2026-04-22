import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<CuentaBancaria> cuentas = new ArrayList<>(List.of(
                new CuentaBancaria("123456789", "Juan Pérez", 1000.0),
                new CuentaBancaria("987654321", "María Gómez", 2000.0),
                new CuentaBancaria("555555555", "Carlos López", 1500.0),
                new CuentaBancaria("111111111", "Ana Martínez", 3000.0),
                new CuentaBancaria("222222222", "Luis Rodríguez", 2500.0)
        ));

        System.out.println("Registre su cuenta");
        System.out.println("Ingrese su número de cuenta:");
        String numeroCuenta = sc.nextLine();
        System.out.println("Ingrese su nombre:");
        String nombreCliente = sc.nextLine();
        System.out.println("Ingrese su saldo inicial:");
        double saldoInicial = sc.nextDouble();
        sc.nextLine();

        CuentaBancaria miCuenta = new CuentaBancaria(numeroCuenta, nombreCliente, saldoInicial);

        cuentas.add(miCuenta);

        System.out.println("Bienvenido, " + nombreCliente + "al sistema bancario");
        int opcion;

        do {
            System.out.println("Que desea hacer");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Transferir");
            System.out.println("5. Historial");
            System.out.println("6. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.println("Su saldo actual es: " + miCuenta.consultarSaldo());
                }
                case 2 -> {
                    System.out.println("Ingrese la cantidad a depositar:");
                    double cantidadDeposito = sc.nextDouble();
                    sc.nextLine();
                    miCuenta.depositar(cantidadDeposito);
                }
                case 3 -> {
                    System.out.println("Ingrese la cantidad a retirar:");
                    double cantidadRetira = sc.nextDouble();
                    sc.nextLine();
                    miCuenta.retirar(cantidadRetira);
                }
                case  4 -> {
                    System.out.println("Ingrese el número de cuenta a transferir:");
                    String numeroCuentaTransferir = sc.nextLine();
                    sc.nextLine();

                    for (CuentaBancaria cuenta : cuentas) {
                        if (cuenta.getNumeroCuenta().equals(numeroCuentaTransferir)) {
                            System.out.println("Cuenta encontrada: " + cuenta.getNombreCliente() + " - " + cuenta.getNumeroCuenta());
                            System.out.println("¿Desea transferir a esta cuenta? (1.Si / 2.No)");
                            int eleccion = sc.nextInt();
                            if (eleccion == 2) {
                                System.out.println("Transferencia cancelada.");
                                break;
                            }
                            System.out.println("Ingrese la cantidad a transferir:");
                            double cantidadTransferencia = sc.nextDouble();
                            sc.nextLine();
                            miCuenta.transferir(cantidadTransferencia, cuenta);

                            cuenta.transferir(10, miCuenta);
                            break;
                        }
                    }
                }
                case 5 -> {
                    System.out.println("Historial de transacciones:");
                    System.out.println(miCuenta.getHistorial());
                }
                case 6 -> System.out.println("Gracias por usar el sistema bancario. ¡Hasta luego!");
            }
        } while (opcion != 6);
    }
}