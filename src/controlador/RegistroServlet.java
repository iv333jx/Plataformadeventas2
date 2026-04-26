package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegistroServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        Usuario u = new Usuario(usuario, clave);
        UsuarioDAO.registrar(u);

        response.sendRedirect("login.jsp");
    }
}
