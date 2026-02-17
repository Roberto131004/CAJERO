package Controllers;
import Models.CajeroModel;
import Views.CajeroView;

public class CajeroController {
    private CajeroModel model;
    private CajeroView view;

    public CajeroController(CajeroModel model, CajeroView view) {
        this.model = model;
        this.view = view;
    }

    public void iniciarSistema() {
        view.mostrarBienvenida();

        if (autenticar()) {
            view.mostrarSaludo(model.getUsuarioActual().getNombre());
            procesarMenu();
        } else {}
    }

    private boolean autenticar() {
        int intentos = 0;
        while (intentos < 3) {
            String pin = view.pedirPin();
            if (model.identificar(pin)) {
                return true;
            } else {
                view.mostrarErrorPin();
                intentos++;
            }
        }
        return false;
    }

    private void procesarMenu() {
        boolean salir = false;
        while (!salir) {
            int opcion = view.mostrarMenu();
            switch (opcion) {
                case 1:
                    view.mostrarSaldo(model.getSaldoActual());
                    break;
                case 2:
                    double retiro = view.pedirCantidad("retirar");
                    if (model.retirar(retiro)) {
                        view.mostrarExito("Retiro exitoso", model.getSaldoActual());
                    } else {
                        view.mostrarError("Fondos insuficientes o cantidad inválida.");
                    }
                    break;
                case 3:
                    double deposito = view.pedirCantidad("depositar");
                    model.depositar(deposito);
                    view.mostrarExito("Depósito exitoso", model.getSaldoActual());
                    break;
                case 4:
                    salir = true;
                    view.mostrarDespedida();
                    break;
                default:
                    view.mostrarError("Opción inválida.");
            }
        }
    }
}