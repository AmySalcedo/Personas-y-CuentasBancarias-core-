import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {

        Persona persona1 = new Persona("Juan Pérez", 30);
        Persona persona2 = new Persona("Ana Gómez", 25);
        Persona persona3 = new Persona("Luis Torres", 40);

        CuentaBancaria cuenta1 = new CuentaBancaria(1000.0, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(2000.0, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(1500.0, persona3);

        cuenta1.depositar(500.0);
        cuenta1.retirar(300.0);

        cuenta2.retirar(100.0);
        cuenta2.depositar(200.0);

        cuenta3.depositar(1000.0);
        cuenta3.retirar(2500.0);

        System.out.println("\n--- Saldos Actuales ---");
        cuenta1.despliegaInformacion();
        cuenta2.despliegaInformacion();
        cuenta3.despliegaInformacion();

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}