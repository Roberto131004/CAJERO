package Models;


import java.util.ArrayList;
import java.util.List;

public class CajeroModel {
    private List<Usuario> usuarios;
    private Usuario usuarioActual;

    public CajeroModel() {
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("1310", "Roberto", 1000000.0));
        usuarios.add(new Usuario("2203", "Victor", 30000.0));
        usuarios.add(new Usuario("2004", "Pedro", 20000.0));
    }
    public boolean identificar(String pin) {
        for (Usuario u : usuarios) {
            if (u.getPin().equals(pin)) {
                usuarioActual = u;
                return true;
            }
        }
        return false;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public double getSaldoActual() {
        return (usuarioActual != null) ? usuarioActual.getSaldo() : 0;
    }

    public boolean retirar(double cantidad) {
        if (usuarioActual != null && cantidad > 0 && cantidad <= usuarioActual.getSaldo()) {
            usuarioActual.retirar(cantidad);
            return true;
        }
        return false;
    }

    public void depositar(double cantidad) {
        if (usuarioActual != null && cantidad > 0) {
            usuarioActual.depositar(cantidad);
        }
    }
}