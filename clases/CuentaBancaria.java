package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentaBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroDeCuenta();
        listaDeCuentaBancarias.add(this);
    }

    private int generarNumeroDeCuenta() {
        Random rand = new Random();
        return 100000 + rand.nextInt(900000);
    }

    public double getSaldo() {
        return saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public int getnumeroCuenta() {
        return numeroCuenta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public void depositar(double monto) {
        if(monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso de $" + monto + " a la cuenta " + numeroCuenta);
        } else {
            System.out.println("El monto del depósito debe ser positivo.");

        }
    }

    public void retirar (double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto + " de la cuenta " + numeroCuenta);
        } else if (monto <=0) {
            System.out.println("El monto del retiro debe ser positivo.");
        } else {
            System.out.println("Fondos insuficientes en la cuenta " + numeroCuenta);
        }
    }

    public void despliegaInformacion() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
        System.out.println("Titular:");
        titular.despliegaInformacion();
        System.out.println("---------------");
    }

    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("=== Información de Todas las Cuentas Bancarias ===");
        for (CuentaBancaria cuenta : listaDeCuentaBancarias) {
            cuenta.despliegaInformacion();
        }
    }
}
