package clase3;

import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private Double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, Double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("\n--- Datos de la cuenta ---");
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo);
    }

    public void depositar(Double cantidad) {
        saldo += cantidad;
    }

    public void retirar(Double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void transferir(CuentaBancaria destino, Double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            destino.saldo += cantidad;
            System.out.println("Transferencia exitosa de " + cantidad + " a " + destino.titular);
        } else {
            System.out.println("Saldo insuficiente para transferir.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular: ");
        String titular = sc.nextLine();
        System.out.print("Ingrese el número de cuenta: ");
        String numeroCuenta = sc.nextLine();
        System.out.print("Ingrese el saldo inicial: ");
        Double saldoInicial = sc.nextDouble();

        CuentaBancaria cuentaUsuario = new CuentaBancaria(titular, numeroCuenta, saldoInicial);

        CuentaBancaria cuentaDestino = new CuentaBancaria("Juansho", "111", 5000.0);

        cuentaUsuario.mostrarDatos();

        System.out.print("\nCantidad a depositar: ");
        Double dep = sc.nextDouble();
        cuentaUsuario.depositar(dep);
        cuentaUsuario.mostrarDatos();

        System.out.print("\nCantidad a retirar: ");
        Double ret = sc.nextDouble();
        cuentaUsuario.retirar(ret);
        cuentaUsuario.mostrarDatos();

        System.out.print("\nCantidad a transferir a la cuenta destino: ");
        Double trans = sc.nextDouble();
        cuentaUsuario.transferir(cuentaDestino, trans);

        cuentaUsuario.mostrarDatos();
        System.out.println("\n--- Datos de la cuenta destino ---");
        cuentaDestino.mostrarDatos();

        sc.close();
    }
}
