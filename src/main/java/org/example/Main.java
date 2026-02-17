package org.example;
import Controllers.CajeroController;
import Models.CajeroModel;
import Views.CajeroView;


public class Main {
    public static void main(String[] args) {
        CajeroModel model = new CajeroModel();
        CajeroView view = new CajeroView();
        CajeroController controller = new CajeroController(model, view);
        controller.iniciarSistema();
    }
}