package Views;
import java.util.Scanner;

public class CajeroView {
    private Scanner scanner;

    public CajeroView() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        System.out.println("--------Bienvenido al Cajero--------");
    }

    public String pedirPin() {
        System.out.print("Ingrese su PIN: ");
        return scanner.nextLine();
    }

    public void mostrarErrorPin() {
        System.out.println("PIN incorrecto.");
    }


    public void mostrarSaludo(String nombre) {
        System.out.println("Bienvenido, " + nombre);
    }
    public int mostrarMenu() {
        System.out.println("1. Ver saldo");
        System.out.println("2. Retirar dinero");
        System.out.println("3. Depositar dinero");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public void mostrarSaldo(double saldo) {
        System.out.println("Su saldo es: $" + saldo);
    }

    public double pedirCantidad(String operacion) {
        System.out.print("Ingrese cantidad a " + operacion + ": ");
        double cantidad = scanner.nextDouble();
        scanner.nextLine();
        return cantidad;
    }

    public void mostrarExito(String mensaje, double nuevoSaldo) {
        System.out.println(mensaje + ". Nuevo saldo: $" + nuevoSaldo);
    }

    public void mostrarError(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarDespedida() {
        System.out.println("Gracias por usar el cajero.");
    }
}
