package dao;

import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private static List<Usuario> listaUsuarios = new ArrayList<>();

    public static void registrar(Usuario u) {
        listaUsuarios.add(u);
    }

    public static boolean validar(String usuario, String clave) {
        for (Usuario u : listaUsuarios) {
            if (u.getUsuario().equals(usuario) && u.getClave().equals(clave)) {
                return true;
            }
        }
        return false;
    }
}
